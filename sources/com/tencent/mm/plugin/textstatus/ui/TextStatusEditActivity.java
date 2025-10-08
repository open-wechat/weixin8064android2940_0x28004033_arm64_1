package com.tencent.mm.plugin.textstatus.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.StatusExptSwitchChangeEvent;
import com.tencent.mm.autogen.events.StatusIconConfigUpdateEvent;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.emoji.view.EmojiPanelInputComponent;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.xeffect.effect.EffectManager;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

@tw4.a(35)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bG\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0005GHIJKB\u0007\u00a2\u0006\u0004\bE\u0010FR$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u0007\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u000bR$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u000bR$\u0010$\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR$\u0010(\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000bR$\u0010,\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010\t\"\u0004\b+\u0010\u000bR$\u00100\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010\u0007\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010\u000bR$\u00104\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u0010\t\"\u0004\b3\u0010\u000bR$\u00108\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u0010\u0007\u001a\u0004\b6\u0010\t\"\u0004\b7\u0010\u000bR\"\u0010<\u001a\u00020\u00058\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b9\u0010\u0007\u001a\u0004\b:\u0010\t\"\u0004\b;\u0010\u000bR\"\u0010@\u001a\u00020\u00058\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b=\u0010\u0007\u001a\u0004\b>\u0010\t\"\u0004\b?\u0010\u000bR\"\u0010D\u001a\u00020\u00058\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\bA\u0010\u0007\u001a\u0004\bB\u0010\t\"\u0004\bC\u0010\u000b\u00a8\u0006L"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lmq/k;", "La45/e;", "Lcom/tencent/mm/ui/tools/w3;", "Landroid/view/View;", "e", "Landroid/view/View;", "getEditLayout", "()Landroid/view/View;", "setEditLayout", "(Landroid/view/View;)V", "editLayout", "o", "getVPoi", "setVPoi", "vPoi", "p", "getVVisibility", "setVVisibility", "vVisibility", "q", "getIconCamera", "setIconCamera", "iconCamera", "r", "getIconText", "setIconText", "iconText", "s", "getIconPoi", "setIconPoi", "iconPoi", "u", "getIconVisibility", "setIconVisibility", "iconVisibility", "C", "getFakePic", "setFakePic", "fakePic", "N", "getLayoutEditDesc", "setLayoutEditDesc", "layoutEditDesc", "P", "getLayoutEditToolContainer", "setLayoutEditToolContainer", "layoutEditToolContainer", "Q", "getLayoutTopicEdit", "setLayoutTopicEdit", "layoutTopicEdit", ExifInterface.GPS_DIRECTION_TRUE, "getBtnTag", "setBtnTag", "btnTag", "U", "T6", "setBtnOk", "btnOk", ExifInterface.LONGITUDE_WEST, "getBtnBack", "setBtnBack", "btnBack", "X", "b7", "setLayoutBlurOption", "layoutBlurOption", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/h7", "com/tencent/mm/plugin/textstatus/ui/i7", "com/tencent/mm/plugin/textstatus/ui/j7", "com/tencent/mm/plugin/textstatus/ui/k7", "com/tencent/mm/plugin/textstatus/ui/l7", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes10.dex */
public final class TextStatusEditActivity extends MMSecDataActivity implements mq.k, a45.e, com.tencent.mm.ui.tools.w3 {

    /* renamed from: p2 */
    public static final h7 f163629p2 = new h7(null);

    /* renamed from: q2 */
    public static final oh5.g f163630q2 = oh5.h.a(g7.f163995d);

    /* renamed from: r2 */
    public static final String f163631r2 = "MMKV_KEY_LAST_STATUS_ROW_ID";

    /* renamed from: s2 */
    public static Bitmap f163632s2;
    public final oh5.g A;
    public boolean A1;
    public final oh5.g B;
    public final oh5.g B1;

    /* renamed from: C, reason: from kotlin metadata */
    public View fakePic;
    public boolean C1;
    public FrameLayout D;
    public boolean D1;
    public final oh5.g E;
    public boolean E1;
    public final oh5.g F;
    public long F1;
    public y45.r G;
    public final long G1;
    public ImageView H;
    public com.tencent.mm.ui.widget.dialog.c4 H1;
    public ImageView I;
    public boolean I1;

    /* renamed from: J */
    public final oh5.g f163633J;
    public final TextStatusEditActivity$statusExptSwitchChangeEventListener$1 J1;
    public final oh5.g K;
    public boolean K1;
    public final oh5.g L;
    public final y7 L1;
    public final oh5.g M;
    public final TextStatusEditActivity$configUpdateListener$1 M1;

    /* renamed from: N, reason: from kotlin metadata */
    public View layoutEditDesc;
    public j7 N1;
    public final TextWatcher O1;

    /* renamed from: P, reason: from kotlin metadata */
    public View layoutEditToolContainer;
    public String P1;

    /* renamed from: Q, reason: from kotlin metadata */
    public View layoutTopicEdit;
    public d30.l0 Q1;
    public final oh5.g R;
    public ProgressDialog R1;
    public final oh5.g S;
    public Integer S1;

    /* renamed from: T */
    public View btnTag;
    public int T1;

    /* renamed from: U, reason: from kotlin metadata */
    public View btnOk;
    public String U1;
    public final oh5.g V;
    public String V1;

    /* renamed from: W */
    public View btnBack;
    public String W1;

    /* renamed from: X, reason: from kotlin metadata */
    public View layoutBlurOption;
    public final ArrayList X1;
    public ImageView Y;
    public boolean Y1;
    public final oh5.g Z;
    public final View.OnClickListener Z1;

    /* renamed from: a2 */
    public final View.OnClickListener f163634a2;

    /* renamed from: b2 */
    public final oh5.g f163635b2;

    /* renamed from: c2 */
    public long f163636c2;

    /* renamed from: d2 */
    public final View.OnClickListener f163637d2;

    /* renamed from: e, reason: from kotlin metadata */
    public View editLayout;

    /* renamed from: e2 */
    public final LinkedList f163639e2;

    /* renamed from: f */
    public EmojiPanelInputComponent f163640f;

    /* renamed from: f2 */
    public int f163641f2;

    /* renamed from: g */
    public TextView f163642g;

    /* renamed from: g2 */
    public boolean f163643g2;

    /* renamed from: h */
    public ImageView f163644h;

    /* renamed from: h2 */
    public boolean f163645h2;

    /* renamed from: i */
    public final oh5.g f163646i;

    /* renamed from: i2 */
    public s44.h0 f163647i2;

    /* renamed from: j2 */
    public e64.o0 f163648j2;

    /* renamed from: k2 */
    public l7 f163649k2;

    /* renamed from: l1 */
    public final oh5.g f163650l1;

    /* renamed from: l2 */
    public String f163651l2;

    /* renamed from: m */
    public final oh5.g f163652m;

    /* renamed from: m2 */
    public boolean f163653m2;

    /* renamed from: n */
    public final oh5.g f163654n;

    /* renamed from: n2 */
    public k7 f163655n2;

    /* renamed from: o, reason: from kotlin metadata */
    public View vPoi;

    /* renamed from: o2 */
    public ProgressDialog f163657o2;

    /* renamed from: p, reason: from kotlin metadata */
    public View vVisibility;

    /* renamed from: p0 */
    public final oh5.g f163659p0;

    /* renamed from: p1 */
    public final oh5.g f163660p1;

    /* renamed from: q, reason: from kotlin metadata */
    public View iconCamera;

    /* renamed from: q1 */
    public final oh5.g f163662q1;

    /* renamed from: r, reason: from kotlin metadata */
    public View iconText;

    /* renamed from: r1 */
    public s44.d1 f163664r1;

    /* renamed from: s, reason: from kotlin metadata */
    public View iconPoi;

    /* renamed from: s1 */
    public int f163666s1;

    /* renamed from: t */
    public final oh5.g f163667t;

    /* renamed from: t1 */
    public boolean f163668t1;

    /* renamed from: u, reason: from kotlin metadata */
    public View iconVisibility;

    /* renamed from: u1 */
    public e64.b0 f163670u1;

    /* renamed from: v */
    public MMEditText f163671v;

    /* renamed from: v1 */
    public int f163672v1;

    /* renamed from: w */
    public final oh5.g f163673w;

    /* renamed from: w1 */
    public com.tencent.mm.ui.tools.z3 f163674w1;

    /* renamed from: x */
    public final oh5.g f163675x;

    /* renamed from: x0 */
    public final oh5.g f163676x0;

    /* renamed from: x1 */
    public Bitmap f163677x1;

    /* renamed from: y */
    public TextView f163678y;

    /* renamed from: y0 */
    public final oh5.g f163679y0;

    /* renamed from: y1 */
    public MMTPEffectVideoLayout f163680y1;

    /* renamed from: z */
    public final oh5.g f163681z;

    /* renamed from: z1 */
    public int f163682z1;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity$statusExptSwitchChangeEventListener$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity$configUpdateListener$1] */
    public TextStatusEditActivity() {
        rg0.j1.d().g(new t54.i());
        this.f163646i = oh5.h.a(new ia(this));
        this.f163652m = oh5.h.a(new ka(this));
        this.f163654n = oh5.h.a(new ja(this));
        this.f163667t = oh5.h.a(new x8(this));
        this.f163673w = oh5.h.a(new u9(this));
        this.f163675x = oh5.h.a(new ga(this));
        this.f163681z = oh5.h.a(new la(this));
        this.A = oh5.h.a(new ma(this));
        this.B = oh5.h.a(new ha(this));
        this.E = oh5.h.a(new b9(this));
        this.F = oh5.h.a(new c9(this));
        this.f163633J = oh5.h.a(new a9(this));
        this.K = oh5.h.a(new u7(this));
        this.L = oh5.h.a(new z8(this));
        this.M = oh5.h.a(new m7(this));
        this.R = oh5.h.a(new fa(this));
        this.S = oh5.h.a(new t8(this));
        this.V = oh5.h.a(new v7(this));
        this.Z = oh5.h.a(new u8(this));
        this.f163659p0 = oh5.h.a(new v8(this));
        this.f163676x0 = oh5.h.a(new ca(this));
        this.f163679y0 = oh5.h.a(new da(this));
        this.f163650l1 = oh5.h.a(new ea(this));
        this.f163660p1 = oh5.h.a(new w8(this));
        oh5.h.a(new aa(this));
        this.f163662q1 = oh5.h.a(new n7(this));
        this.f163672v1 = p64.z0.f325517a.c();
        this.B1 = oh5.h.a(s8.f164315d);
        this.G1 = 2000L;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.J1 = new IListener<StatusExptSwitchChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity$statusExptSwitchChangeEventListener$1
            {
                this.__eventId = -926402883;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusExptSwitchChangeEvent event = (StatusExptSwitchChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                String str = event.f52205g.f214187a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "statusExptSwitchChangeEventListener callback: %s", str);
                if (!str.equals("ACTION_NEED_HANDLE_LAST_RESP")) {
                    return false;
                }
                this.f163684d.C1 = true;
                return false;
            }
        };
        this.L1 = new y7(this);
        this.M1 = new IListener<StatusIconConfigUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity$configUpdateListener$1
            {
                this.__eventId = -1315263948;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusIconConfigUpdateEvent event = (StatusIconConfigUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                TextStatusEditActivity textStatusEditActivity = this.f163683d;
                ((rd5.t0) rd5.t0.f344539d).B(new r7(event, textStatusEditActivity));
                return false;
            }
        };
        this.N1 = j7.f164083d;
        this.O1 = new ba(this);
        this.S1 = 0;
        this.U1 = "";
        this.V1 = "";
        this.W1 = "";
        this.X1 = new ArrayList();
        this.Z1 = new na(this);
        this.f163634a2 = new d9(this);
        this.f163635b2 = oh5.h.a(y8.f164461d);
        this.f163637d2 = new q7(this);
        this.f163639e2 = new LinkedList();
        this.f163651l2 = "";
    }

    public final void A7(Bitmap bitmap) {
        y9 y9Var = new y9(bitmap, this);
        if (kotlin.jvm.internal.o.b(Looper.getMainLooper(), Looper.myLooper())) {
            y9Var.invoke();
        } else {
            h7().post(new x9(y9Var));
        }
    }

    public final void B7() {
        if (p64.i.a().I()) {
            V6().f219018g.f219264e = "1080";
        }
        String str = V6().f219018g.f219264e;
        boolean z16 = false;
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        e64.h2 h2Var = (e64.h2) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this, 8, e64.h2.class);
        if (h2Var != null) {
            LinkedList linkedList = h2Var.f219129i;
            if (!linkedList.contains(str)) {
                linkedList.add(str);
            }
            s44.d1 d1Var = this.f163664r1;
            if (d1Var != null && d1Var.f218985i == 5) {
                z16 = true;
            }
            if (z16 || this.f163666s1 == 2) {
                h2Var.f219154y = linkedList.size() > 1 ? 1L : 0L;
            }
        }
        p64.f.U(p64.i.a(), this.f163644h, str, null, null, null, false, false, 124, null);
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        if (this.f163682z1 >= 1) {
            if (!z16) {
                i16 = 0;
            }
            this.A1 = z16;
            l7(i16);
        }
    }

    public final void C7(int i16) {
        g7().setVisibility(i16);
        oh5.g gVar = this.f163667t;
        if (i16 == 0) {
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((ImageView) value).setVisibility(0);
        } else {
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((ImageView) value2).setVisibility(8);
        }
    }

    public final void D7(String str) {
        TextView textView;
        TextView textView2 = this.f163642g;
        if (textView2 != null) {
            textView2.setText(str);
        }
        EmojiPanelInputComponent emojiPanelInputComponent = this.f163640f;
        if (emojiPanelInputComponent != null) {
            emojiPanelInputComponent.setSmileySendButtonText(str);
        }
        if ((p64.i.a().I() || p64.i.a().F()) && (textView = this.f163642g) != null) {
            textView.setVisibility(8);
        }
    }

    public final void E7(int i16) {
        TextView textView;
        if (i16 == 0) {
            TextView textView2 = this.f163678y;
            if (textView2 == null) {
                return;
            }
            textView2.setText(getContext().getString(R.string.jxd));
            return;
        }
        if (i16 == 1) {
            TextView textView3 = this.f163678y;
            if (textView3 == null) {
                return;
            }
            textView3.setText(getContext().getString(R.string.mda));
            return;
        }
        if (i16 != 2) {
            if (i16 == 3 && (textView = this.f163678y) != null) {
                textView.setText(getContext().getString(R.string.jxe));
                return;
            }
            return;
        }
        TextView textView4 = this.f163678y;
        if (textView4 == null) {
            return;
        }
        textView4.setText(getContext().getString(R.string.mdb));
    }

    public final void F7(String str) {
        if (System.currentTimeMillis() - this.F1 > this.G1) {
            this.F1 = System.currentTimeMillis();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(this);
            b4Var.f198353c = str;
            b4Var.b(R.raw.icons_outlined_info);
            this.H1 = b4Var.c();
        }
    }

    public final void G7() {
        if (this.f163653m2) {
            return;
        }
        String string = Z6().getText().toString();
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
        if (h2Var != null) {
            h2Var.f219141s = com.tencent.mm.ui.tools.q3.e(string, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2);
            h2Var.H = com.tencent.mm.sdk.platformtools.x8.K0(V6().f219028t) ? 0L : 1L;
            h2Var.M = n54.e.a(V6()) ? 1L : 0L;
            h2Var.f219151x = com.tencent.mm.sdk.platformtools.x8.D0(h2Var.W, string) ? 0L : 1L;
            h2Var.F1 = ((Number) f64.o.f226133a.d(p64.f1.a(), false).f319907d).longValue();
        }
        z80.e eVar2 = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        e64.h2 h2Var2 = (e64.h2) ((y80.e) eVar2).ya(context2, 8, e64.h2.class);
        if (h2Var2 != null) {
            h2Var2.f219155y0 = X6();
            if (this.K1) {
                ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).sa(8, "StatusTextPost_" + h2Var2.f219124d, h2Var2, new f64.m(h2Var2));
            } else {
                ((rd5.t0) rd5.t0.f344539d).g(new f64.n(h2Var2, 3L, "", ""));
            }
        }
        this.f163653m2 = true;
    }

    public final void H7() {
        EffectManager effectManager;
        EffectManager effectManager2;
        boolean zA = n54.e.a(V6());
        oh5.g gVar = this.f163659p0;
        oh5.g gVar2 = this.Z;
        if (!zA) {
            View viewB7 = b7();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.85f));
            Collections.reverse(arrayList);
            ie0.a.d(viewB7, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "updateBlurStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewB7.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewB7, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "updateBlurStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ImageView imageView = this.Y;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("ivBlur");
                throw null;
            }
            imageView.setVisibility(0);
            Object value = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((ImageView) value).setVisibility(8);
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((TextView) value2).setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_6));
            ImageView imageView2 = this.I;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163680y1;
            if (mMTPEffectVideoLayout != null && (effectManager = mMTPEffectVideoLayout.getEffectManager()) != null) {
                effectManager.p(ra5.k.BlurEffect);
            }
            if (this.f163677x1 != null) {
                h7().setImageBitmap(this.f163677x1);
                return;
            }
            return;
        }
        View viewB72 = b7();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(viewB72, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "updateBlurStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewB72.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(viewB72, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "updateBlurStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ImageView imageView3 = this.Y;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("ivBlur");
            throw null;
        }
        imageView3.setVisibility(8);
        Object value3 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((ImageView) value3).setVisibility(0);
        Object value4 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((TextView) value4).setTextColor(getContext().getResources().getColor(R.color.an));
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.f163680y1;
        ra5.b bVarB = (mMTPEffectVideoLayout2 == null || (effectManager2 = mMTPEffectVideoLayout2.getEffectManager()) == null) ? null : effectManager2.b();
        if (bVarB != null) {
            bVarB.d(5.0f);
        }
        if (bVarB != null) {
            bVarB.e(1.0f);
        }
        if (f163632s2 != null) {
            h7().setImageBitmap(f163632s2);
        }
    }

    public final void I7() {
        T6().setEnabled(true);
        if (T6().isEnabled()) {
            View viewA7 = a7();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewA7, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "updateFakeBtnOkVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA7.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewA7, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "updateFakeBtnOkVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewA72 = a7();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewA72, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "updateFakeBtnOkVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA72.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewA72, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "updateFakeBtnOkVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void J7(Intent intent, String str) {
        e64.h2 h2Var = (e64.h2) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this, 8, e64.h2.class);
        if (h2Var != null) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra(str) : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            h2Var.G1 = new LinkedList(stringArrayListExtra);
        }
    }

    @Override // a45.e
    public void K5(String str) {
        String string = getString(R.string.ite);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        F7(string);
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
        if (h2Var != null) {
            h2Var.B++;
        }
    }

    public final void K7() {
        String str = V6().f219028t;
        String str2 = V6().Q;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                C7(8);
                return;
            } else {
                g7().setText(str);
                C7(0);
                return;
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str2 = str2 + " \u00b7 " + str;
        }
        g7().setText(str2);
        C7(0);
    }

    public final void L6(int i16, String str, String str2) throws NoSuchAlgorithmException {
        M6();
        k7 k7VarU6 = U6();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String oriVideoFilePath = this.f163651l2;
        kotlin.jvm.internal.o.g(oriVideoFilePath, "oriVideoFilePath");
        k7VarU6.b();
        n54.e.b(k7VarU6.f164107a);
        k7VarU6.f164112f = false;
        k7VarU6.f164110d = i16;
        k7VarU6.f164109c = str2;
        if (i16 == 1) {
            k7VarU6.f164114h = com.tencent.mm.vfs.w6.l(str);
            k7VarU6.f164115i = rj.k.e(str);
            String strA = d64.l.f208437a.a(str);
            k7VarU6.f164108b = strA;
            k7VarU6.f164111e = true;
            k7VarU6.f164116j = com.tencent.mm.vfs.w6.l(strA);
        } else if (i16 == 2) {
            if (wk5.n0.K(oriVideoFilePath)) {
                k7VarU6.f164114h = com.tencent.mm.vfs.w6.l(str);
                k7VarU6.f164115i = rj.k.e(str);
            } else {
                k7VarU6.f164114h = com.tencent.mm.vfs.w6.l(oriVideoFilePath);
                k7VarU6.f164115i = rj.k.e(oriVideoFilePath);
            }
            k7VarU6.f164108b = str;
            k7VarU6.f164116j = com.tencent.mm.vfs.w6.l(str);
            String str3 = k7VarU6.f164108b;
            if (str3 != null) {
                e80.x0 x0VarAa = ((d80.f2) ((e80.y0) bv4.n0.c(e80.y0.class))).aa(str3);
                k7VarU6.f164113g = (x0VarAa != null ? x0VarAa.f219713d : 0L) / 1000;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "[updateFromGallery] oriLen:" + k7VarU6.f164114h + " finalLen:" + k7VarU6.f164116j + " type:" + i16, null);
        k7VarU6.a(context);
        k7(str, i16);
        if (n54.e.a(V6())) {
            V6().f219029u ^= 1;
        }
        H7();
        M7();
        I7();
        ((m64.d) d05.z.f207384a.a(this).a(m64.d.class)).f302897h = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L7(e64.o0 r6, e64.o0 r7) {
        /*
            r5 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = n54.a.d(r6)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L16
            boolean r0 = wk5.n0.K(r0)
            if (r0 == 0) goto L14
            goto L16
        L14:
            r0 = r1
            goto L17
        L16:
            r0 = r2
        L17:
            if (r0 != 0) goto L41
            s44.h0 r0 = r5.W6()
            if (r0 == 0) goto L2d
            h64.v0 r0 = (h64.v0) r0
            s44.o0 r3 = r0.f259486e
            s44.o0 r0 = r0.f259484c
            boolean r0 = kotlin.jvm.internal.o.b(r3, r0)
            if (r0 != r2) goto L2d
            r0 = r2
            goto L2e
        L2d:
            r0 = r1
        L2e:
            if (r0 == 0) goto L8f
            s44.h0 r0 = r5.W6()
            if (r0 == 0) goto L3e
            boolean r0 = r0.j()
            if (r0 != r2) goto L3e
            r0 = r2
            goto L3f
        L3e:
            r0 = r1
        L3f:
            if (r0 == 0) goto L8f
        L41:
            r0 = 0
            if (r7 == 0) goto L49
            java.lang.String r3 = n54.a.d(r7)
            goto L4a
        L49:
            r3 = r0
        L4a:
            n54.a.g(r6, r3)
            if (r7 == 0) goto L54
            java.lang.String r3 = n54.a.a(r7)
            goto L55
        L54:
            r3 = r0
        L55:
            e64.c0 r4 = r6.f219271o
            if (r4 != 0) goto L5a
            goto L5c
        L5a:
            r4.f219048f = r3
        L5c:
            if (r7 == 0) goto L63
            java.lang.String r3 = n54.a.e(r7)
            goto L64
        L63:
            r3 = r0
        L64:
            e64.c0 r4 = r6.f219271o
            if (r4 != 0) goto L69
            goto L6b
        L69:
            r4.f219049g = r3
        L6b:
            if (r7 == 0) goto L72
            java.lang.String r3 = n54.a.c(r7)
            goto L73
        L72:
            r3 = r0
        L73:
            e64.c0 r4 = r6.f219271o
            if (r4 != 0) goto L78
            goto L7a
        L78:
            r4.f219050h = r3
        L7a:
            if (r7 == 0) goto L81
            java.util.LinkedList r3 = n54.a.b(r7)
            goto L86
        L81:
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
        L86:
            n54.a.f(r6, r3)
            if (r7 == 0) goto L8d
            java.lang.String r0 = r7.f219267h
        L8d:
            r6.f219267h = r0
        L8f:
            if (r7 == 0) goto L95
            java.util.LinkedList r7 = r7.f219266g
            if (r7 != 0) goto L9a
        L95:
            java.util.LinkedList r7 = new java.util.LinkedList
            r7.<init>()
        L9a:
            r6.f219266g = r7
            java.lang.String r7 = n54.a.d(r6)
            if (r7 == 0) goto La8
            boolean r7 = wk5.n0.K(r7)
            if (r7 == 0) goto La9
        La8:
            r1 = r2
        La9:
            if (r1 != 0) goto Lbc
            java.util.LinkedList r7 = r6.f219266g
            int r7 = r7.size()
            if (r7 != 0) goto Lbc
            java.util.LinkedList r7 = r6.f219266g
            java.util.LinkedList r6 = n54.a.b(r6)
            r7.addAll(r6)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity.L7(e64.o0, e64.o0):void");
    }

    public final void M6() {
        this.f163668t1 = true;
        V6().f219029u &= -9;
        U6().b();
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
        if (h2Var != null) {
            s44.d1 d1Var = this.f163664r1;
            if (d1Var != null && d1Var.f218985i == 5) {
                h2Var.f219157z = 1L;
            }
            int i16 = this.f163666s1;
            if (i16 == 1 || i16 == 2) {
                h2Var.f219157z = 1L;
            }
        }
        n54.e.b(V6());
        O6();
        z7();
        e64.o0 topicInfo = V6().f219018g;
        kotlin.jvm.internal.o.f(topicInfo, "topicInfo");
        L7(topicInfo, null);
        M7();
        I7();
        Object value = ((oh5.n) this.A).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((ImageView) value).setVisibility(8);
        ((m64.d) d05.z.f207384a.a(this).a(m64.d.class)).f302897h = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M7() {
        /*
            Method dump skipped, instructions count: 678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity.M7():void");
    }

    public final void N6() {
        y45.r rVar;
        StringBuilder sb6 = new StringBuilder("destroyThirdBackManual() called thirdBack:");
        sb6.append(this.G);
        sb6.append('@');
        y45.r rVar2 = this.G;
        sb6.append(rVar2 != null ? Integer.valueOf(rVar2.hashCode()) : null);
        sb6.append(" stack:");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", sb6.toString(), null);
        AppCompatActivity context = getContext();
        if ((context instanceof MMFragmentActivity) && (rVar = this.G) != null) {
            rVar.y4((MMFragmentActivity) context);
        }
        y45.r rVar3 = this.G;
        if (rVar3 != null) {
            rVar3.onDestroy();
        }
        this.G = null;
        this.f163649k2 = null;
    }

    public final void O6() {
        y64.b player;
        y64.b player2;
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163680y1;
        if (mMTPEffectVideoLayout != null && (player2 = mMTPEffectVideoLayout.getPlayer()) != null) {
            ((y64.v) player2).P();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout2 = this.f163680y1;
        if (mMTPEffectVideoLayout2 != null && (player = mMTPEffectVideoLayout2.getPlayer()) != null) {
            player.recycle();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout3 = this.f163680y1;
        if (mMTPEffectVideoLayout3 != null) {
            mMTPEffectVideoLayout3.g();
        }
        this.f163680y1 = null;
        FrameLayout frameLayout = this.D;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:282:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0470  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P6() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity.P6():void");
    }

    public final String Q6(e64.b0 extInfo) {
        String str;
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        String str2 = extInfo.f219014J;
        if (str2 == null || str2.length() == 0) {
            str = extInfo.f219024p;
            if (str == null) {
                return "";
            }
        } else {
            str = extInfo.f219014J;
            if (str == null) {
                return "";
            }
        }
        return str;
    }

    public final b64.f R6() {
        s44.d1 d1Var = this.f163664r1;
        String str = d1Var != null ? d1Var.E : null;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            return null;
        }
        return r44.f0.f341985a.H().r(str);
    }

    public final String S6(String str) throws IOException {
        Bitmap frameAtTime;
        String str2 = ((pq3.p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).da() + com.tencent.mm.vfs.w6.q(str);
        fo.d dVar = new fo.d();
        try {
            try {
                dVar.setDataSource(str);
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(0L);
                ie0.a.d(dVar, aVar.b(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "genThumbFromVideo", "(Ljava/lang/String;)Ljava/lang/String;", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
                je0.c.f279565a.set(aVar);
                long jLongValue = ((Long) aVar.a(0)).longValue();
                je0.c.a();
                frameAtTime = dVar.getFrameAtTime(jLongValue);
                ie0.a.e(dVar, frameAtTime, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "genThumbFromVideo", "(Ljava/lang/String;)Ljava/lang/String;", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextStatus.TextStatusEditActivity", "savebitmap error %s", e16.getMessage());
            }
            if (frameAtTime == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextStatus.TextStatusEditActivity", "get bitmap error", null);
                return "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "getBitmap1 %d %d", Integer.valueOf(frameAtTime.getWidth()), Integer.valueOf(frameAtTime.getHeight()));
            com.tencent.mm.sdk.platformtools.x.z0(frameAtTime, 80, Bitmap.CompressFormat.JPEG, str2, true);
            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "getBitmap2 %d %d", Integer.valueOf(optionsJ0.outWidth), Integer.valueOf(optionsJ0.outHeight));
            try {
                dVar.release();
            } catch (Exception unused) {
            }
            return str2;
        } finally {
            try {
                dVar.release();
            } catch (Exception unused2) {
            }
        }
    }

    public final View T6() {
        View view = this.btnOk;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("btnOk");
        throw null;
    }

    public final k7 U6() {
        k7 k7Var = this.f163655n2;
        if (k7Var != null) {
            return k7Var;
        }
        kotlin.jvm.internal.o.o("curLocalMediaStruct");
        throw null;
    }

    public final e64.b0 V6() {
        e64.b0 b0Var = this.f163670u1;
        if (b0Var != null) {
            return b0Var;
        }
        kotlin.jvm.internal.o.o("curTextStatusExtInfo");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final s44.h0 W6() {
        /*
            r6 = this;
            e64.b0 r0 = r6.V6()
            e64.o0 r0 = r0.f219018g
            s44.h0 r1 = r6.f163647i2
            r2 = 0
            if (r1 != 0) goto Ld
        Lb:
            r3 = r2
            goto L1e
        Ld:
            e64.o0 r1 = r6.f163648j2
            r3 = 1
            if (r1 == 0) goto L1a
            boolean r1 = com.tencent.mm.plugin.textstatus.ui.c.b(r1, r0)
            if (r1 != r3) goto L1a
            r1 = r3
            goto L1b
        L1a:
            r1 = r2
        L1b:
            if (r1 != 0) goto L1e
            goto Lb
        L1e:
            if (r3 != 0) goto L85
            s44.h0 r1 = r6.f163647i2
            if (r1 == 0) goto L27
            r1.n()
        L27:
            r1 = 0
            r6.f163647i2 = r1
            r6.f163648j2 = r1
            h64.z0 r3 = h64.z0.f259495a     // Catch: java.lang.Throwable -> L34
            h64.v0 r3 = new h64.v0     // Catch: java.lang.Throwable -> L34
            r3.<init>()     // Catch: java.lang.Throwable -> L34
            goto L3f
        L34:
            r3 = move-exception
            java.lang.String r4 = "customps err"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r5 = "MicroMsg.TextStatus.TextStatusEditActivity"
            com.tencent.mm.sdk.platformtools.m2.n(r5, r3, r4, r2)
            r3 = r1
        L3f:
            r6.f163647i2 = r3
            if (r3 == 0) goto L54
            if (r0 == 0) goto L4a
            java.util.LinkedList r2 = n54.a.b(r0)
            goto L4b
        L4a:
            r2 = r1
        L4b:
            if (r0 == 0) goto L50
            java.util.LinkedList r4 = r0.f219266g
            goto L51
        L50:
            r4 = r1
        L51:
            r3.r(r1, r2, r4)
        L54:
            e64.o0 r2 = new e64.o0
            r2.<init>()
            if (r0 == 0) goto L5f
            java.lang.String r1 = n54.a.d(r0)
        L5f:
            n54.a.g(r2, r1)
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            if (r0 == 0) goto L70
            java.util.LinkedList r3 = r0.f219266g
            if (r3 == 0) goto L70
            r1.addAll(r3)
        L70:
            r2.f219266g = r1
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            if (r0 == 0) goto L80
            java.util.LinkedList r0 = n54.a.b(r0)
            r1.addAll(r0)
        L80:
            n54.a.f(r2, r1)
            r6.f163648j2 = r2
        L85:
            s44.h0 r0 = r6.f163647i2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity.W6():s44.h0");
    }

    public final String X6() {
        TextView textView;
        CharSequence text;
        if (!p64.i.a().a(V6().f219018g.f219264e) || (textView = this.f163642g) == null || (text = textView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    public final EmojiStatusView Y6() {
        Object value = this.K.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (EmojiStatusView) value;
    }

    public final MMEditText Z6() {
        MMEditText mMEditText = this.f163671v;
        if (mMEditText != null) {
            return mMEditText;
        }
        kotlin.jvm.internal.o.o("etDesc");
        throw null;
    }

    public final View a7() {
        Object value = this.V.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View b7() {
        View view = this.layoutBlurOption;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("layoutBlurOption");
        throw null;
    }

    public final FrameLayout c7() {
        Object value = ((oh5.n) this.E).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout d7() {
        Object value = ((oh5.n) this.F).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final e64.h2 e7() {
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
    }

    @Override // a45.e
    public void f1(String str) throws IOException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "Set New, GenThumbWhenUpload=" + U6().f164111e + ", " + com.tencent.mm.sdk.platformtools.x8.G1(str), null);
        if (!U6().f164111e) {
            P6();
            return;
        }
        this.f163657o2 = tw4.e1.P(this, getString(R.string.hly), getString(R.string.hly), false, false, null);
        ((rd5.t0) rd5.t0.f344539d).g(new t7(this));
    }

    public final FrameLayout f7() {
        Object value = ((oh5.n) this.f163650l1).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FrameLayout) value;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        ResultReceiver resultReceiver;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "finish: ", null);
        hideVKB();
        G7();
        if (!this.K1 && (resultReceiver = (ResultReceiver) ((oh5.n) this.f163662q1).getValue()) != null) {
            resultReceiver.send(0, null);
        }
        super.finish();
        getContext().overridePendingTransition(R.anim.p, R.anim.dd);
    }

    public final TextView g7() {
        Object value = ((oh5.n) this.f163675x).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.czc;
    }

    public final ImageView h7() {
        Object value = this.f163681z.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final void i7() {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (pp4.u.a(this, "android.permission.CAMERA", 18, "", "")) {
            new SightParams(1, 0);
            String strA = aw0.a3.a(tf1.a.a());
            String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, strA, true);
            String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, strA, true);
            s14.d dVar = s14.d.f351461b;
            RecordConfigProvider recordConfigProviderF = RecordConfigProvider.f(strCb, strLb, ((s14.c) dVar.a()).f351460p, ((s14.c) dVar.a()).f351460p.f66757h * 1000, 15);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_c2c_ignore_remux_without_edit, false)) {
                recordConfigProviderF.f146455d = 2;
            }
            UICustomParam uICustomParam = new UICustomParam((go.a) null);
            Map map = uICustomParam.f61692h;
            ((HashMap) map).put("plugin_filter", Boolean.TRUE);
            ((HashMap) map).put("plugin_poi", true);
            ((HashMap) map).put("plugin_tip", true);
            ((HashMap) map).put("plugin_menu", true);
            recordConfigProviderF.f146463o = uICustomParam;
            recordConfigProviderF.f146470v = Boolean.FALSE;
            recordConfigProviderF.K = false;
            recordConfigProviderF.L = false;
            recordConfigProviderF.N = true;
            recordConfigProviderF.f146466r = Boolean.TRUE;
            recordConfigProviderF.f146465q = 4;
            recordConfigProviderF.a(2, "com.tencent.mm.plugin.vlog.ui.video.textstatus.RecordTextStatusEditVideoPluginLayout");
            recordConfigProviderF.a(1, "com.tencent.mm.plugin.textstatus.ui.TextStatusEditPhotoPluginLayout");
            recordConfigProviderF.a(0, "com.tencent.mm.plugin.textstatus.ui.TextStatusRecordPluginLayout");
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new z7(this, recordConfigProviderF, this, null), 3, null);
        }
    }

    public final void j7(IEmojiInfo iEmojiInfo) {
        String md52;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "handleEmojiInfoSelect: emojiInfo:" + iEmojiInfo, null);
        this.N1 = j7.f164084e;
        Object value = ((oh5.n) this.L).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "switchEditContent", "(Lcom/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$EditContentType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "switchEditContent", "(Lcom/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$EditContentType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        I7();
        Y6().setEmojiInfo(iEmojiInfo);
        e64.h2 h2VarE7 = e7();
        if (h2VarE7 != null) {
            if (iEmojiInfo == null || (md52 = iEmojiInfo.getMd5()) == null) {
                md52 = "";
            }
            h2VarE7.f219146u1 = md52;
        }
        Object value2 = ((oh5.n) this.f163673w).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((NestedScrollView) value2).postDelayed(new a8(this), 100L);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k7(java.lang.String r22, int r23) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity.k7(java.lang.String, int):void");
    }

    public final void l7(int i16) {
        Integer num = this.S1;
        if (num != null && num.intValue() == i16) {
            return;
        }
        this.S1 = Integer.valueOf(i16);
        if (this.f163682z1 >= 1) {
            oh5.g gVar = this.f163654n;
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ViewGroup.LayoutParams layoutParams = ((View) value).getLayoutParams();
            layoutParams.height = i16;
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((View) value2).setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = Y6().getLayoutParams();
            int iH = i16 > 0 ? is4.a.h(this, R.dimen.ac1) : is4.a.h(this, R.dimen.ac0);
            layoutParams2.width = iH;
            layoutParams2.height = iH;
            Y6().setLayoutParams(layoutParams2);
        }
        oh5.g gVar2 = this.f163633J;
        if (i16 > 0) {
            int iE = i16 - lk.e(getContext(), R.dimen.cn);
            View view = this.layoutEditToolContainer;
            if (view != null) {
                view.setTranslationY(Math.min(-iE, 0.0f));
            }
            Object value3 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            LinearLayout linearLayout = (LinearLayout) value3;
            ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
            layoutParams4.bottomMargin = i16;
            linearLayout.setLayoutParams(layoutParams4);
            return;
        }
        getWindow().setNavigationBarColor(getResources().getColor(R.color.w));
        Object value4 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((LinearLayout) value4).setTranslationY(0.0f);
        View view2 = this.layoutEditToolContainer;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
        }
        Object value5 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        LinearLayout linearLayout2 = (LinearLayout) value5;
        ViewGroup.LayoutParams layoutParams5 = linearLayout2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.bottomMargin = lk.e(getContext(), R.dimen.dp);
        linearLayout2.setLayoutParams(layoutParams6);
    }

    public final void m7(String str, i7 i7Var) {
        z7();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "trydownload imgback:" + str, null);
        this.Q1 = new g8(str, this, i7Var);
        this.R1 = tw4.e1.P(this, getString(R.string.hly), getString(R.string.hly), false, true, null);
        ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(str, this.Q1);
        this.P1 = str;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        if (this.f163682z1 >= 1) {
            return;
        }
        l7(i16);
    }

    public final void n7() {
        Object[] objArr;
        boolean z16;
        String strD;
        if (t7()) {
            View viewFindViewById = findViewById(R.id.d9q);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "showEducationLayout", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "showEducationLayout", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            findViewById(R.id.d9q).setBackground(new BitmapDrawable(getResources(), com.tencent.mm.sdk.platformtools.x.X(this.f163672v1)));
            TextView textView = (TextView) findViewById(R.id.d9t);
            if (textView != null) {
                oj.p0(textView.getPaint());
            }
            e64.h2 h2Var = (e64.h2) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this, 8, e64.h2.class);
            if (h2Var != null) {
                h2Var.Q = 1;
            }
            SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_NEW_TIPS_SHOW_BOOLEAN, Boolean.TRUE);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_EDUCATION_FLAG_INT, 0);
            findViewById(R.id.d9o).setOnClickListener(new z9(this));
            objArr = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "show education", null);
            z16 = true;
        } else {
            objArr = null;
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "initEditText allow input text", objArr);
        Z6().getViewTreeObserver().addOnGlobalLayoutListener(this.L1);
        Z6().post(new i8(this));
        ql3.f.INSTANCE.idkeyStat(1629L, 0L, 1L, false);
        s44.d1 d1Var = this.f163664r1;
        if (!(d1Var != null && d1Var.f218985i == 11)) {
            e64.o0 o0Var = V6().f219018g;
            if (o0Var == null || (strD = n54.a.d(o0Var)) == null) {
                strD = "";
            }
            if (!wk5.i0.l(strD, "@weapp", false)) {
                return;
            }
        }
        SimpleDateFormat simpleDateFormat2 = s44.r1.f351856a;
        rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_TOPIC_TIPS_SHOW_V1_BOOLEAN, false);
    }

    public final void o7(b64.f fVar) {
        View view;
        k7 k7VarU6 = U6();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k7VarU6.b();
        boolean z16 = false;
        if (fVar != null) {
            int i16 = fVar.field_MediaType;
            String str = fVar.field_UserName;
            p64.n nVar = p64.n.f325388a;
            if (i16 == 1) {
                k7VarU6.f164109c = nVar.g("thumb", fVar.field_StatusID, fVar.field_MediaThumbUrl);
                k7VarU6.f164108b = nVar.g("image", fVar.field_StatusID, fVar.field_MediaUrl);
                k7VarU6.f164112f = false;
            } else if (i16 == 2) {
                k7VarU6.f164109c = nVar.g("thumb", fVar.field_StatusID, fVar.field_MediaThumbUrl);
                if (kotlin.jvm.internal.o.b(tf1.a.a(), str)) {
                    String strG = nVar.g("video", fVar.field_StatusID, fVar.field_MediaUrl);
                    k7VarU6.f164108b = strG;
                    if (!com.tencent.mm.vfs.w6.k(strG)) {
                        k7VarU6.f164108b = fVar.field_MediaUrl;
                    }
                } else {
                    k7VarU6.f164108b = fVar.field_MediaUrl;
                }
                k7VarU6.f164112f = false;
            }
            k7VarU6.f164110d = i16;
            long jL = com.tencent.mm.vfs.w6.l(k7VarU6.f164108b);
            k7VarU6.f164116j = jL;
            k7VarU6.f164114h = jL;
            k7VarU6.f164115i = rj.k.e(k7VarU6.f164108b);
            k7VarU6.a(context);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "[update] media oriLen:" + k7VarU6.f164114h + " finalLen:" + k7VarU6.f164116j + " type:" + i16 + ", useDefaultBackground:" + k7VarU6.f164112f, null);
        }
        boolean z17 = !TextUtils.isEmpty(U6().f164108b);
        if (U6().f164110d == 0 || !z17) {
            z7();
            z16 = true;
        }
        if (z16 || (view = this.fakePic) == null) {
            return;
        }
        view.post(new n8(this, fVar));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws NoSuchAlgorithmException, IOException {
        String strL;
        String stringExtra;
        String stringExtra2;
        int size;
        String str;
        byte[] byteArrayExtra;
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "onActivityResult", null);
        super.onActivityResult(i16, i17, intent);
        int i18 = 3;
        int i19 = 2;
        strL = "";
        switch (i16) {
            case 3:
                if (i17 == -1) {
                    if (intent == null || (stringExtra = intent.getStringExtra("STATUS_TYPE_IMG")) == null) {
                        stringExtra = "";
                    }
                    V6().f219018g.f219264e = stringExtra;
                    B7();
                    if (intent != null && (stringExtra2 = intent.getStringExtra("STATUS_TYPE_CUSTOM_TITLE")) != null) {
                        strL = stringExtra2;
                    }
                    if (!p64.i.a().a(stringExtra)) {
                        strL = p64.i.a().l(stringExtra);
                    }
                    D7(strL);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "onActivityResult: pick icon back " + stringExtra + ", " + strL, null);
                    this.D1 = intent != null ? intent.getBooleanExtra("KEY_IS_FROM_RECENT_STATUS", false) : false;
                    this.E1 = intent != null ? intent.getBooleanExtra("KEY_IS_FROM_CUSTOM_ICON_RECOMMEND", false) : false;
                }
                int intExtra = intent != null ? intent.getIntExtra("ClkCustomIconCount", 0) : 0;
                int intExtra2 = intent != null ? intent.getIntExtra("CustomTitleTooLongCount", 0) : 0;
                z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
                AppCompatActivity context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
                if (h2Var != null) {
                    h2Var.f219135p0 += intExtra;
                    h2Var.f219152x0 += intExtra2;
                    h2Var.f219156y1 = intent != null ? intent.getIntExtra("KEY_CLK_USER_DEFINE_ICON_COUNT", 0) : 0;
                    h2Var.f219158z1 = intent != null ? intent.getIntExtra("KEY_CLK_ADD_ICON_TO_CUSTOM_TITLE_COUNT", 0) : 0;
                }
                J7(intent, "KEY_LAST_CUSTOM_ICON_RECOMMEND_LIST");
                s44.d1 d1Var = this.f163664r1;
                if (d1Var != null) {
                    d1Var.K = intent != null ? intent.getIntExtra("KEY_SWITCH_ICON_BREATH_ANIM_PLAY_COUNT", 0) : 0;
                }
                I7();
                break;
            case 4:
                if (intent != null) {
                    this.T1 = intent.getIntExtra("Ktag_range_index", 0);
                    String stringExtra3 = intent.getStringExtra("Klabel_name_list");
                    if (stringExtra3 == null) {
                        stringExtra3 = "";
                    }
                    this.U1 = stringExtra3;
                    String stringExtra4 = intent.getStringExtra("Kother_user_name_list");
                    if (stringExtra4 == null) {
                        stringExtra4 = "";
                    }
                    this.V1 = stringExtra4;
                    String stringExtra5 = intent.getStringExtra("Kchat_room_name_list");
                    this.W1 = stringExtra5 != null ? stringExtra5 : "";
                    if (s7()) {
                        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("label_id");
                        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
                            this.X1.clear();
                        } else {
                            this.X1.clear();
                            this.X1.addAll(stringArrayListExtra);
                        }
                    }
                    this.Y1 = intent.getBooleanExtra("k_last_range_user_clicked", false);
                    u7();
                    int i26 = this.T1;
                    if (i26 == 0) {
                        this.f163641f2 = 0;
                    }
                    E7(i26);
                    z80.e eVar2 = (z80.e) bv4.n0.c(z80.e.class);
                    AppCompatActivity context2 = getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    e64.h2 h2Var2 = (e64.h2) ((y80.e) eVar2).ya(context2, 8, e64.h2.class);
                    if (h2Var2 != null) {
                        h2Var2.f219123J = this.f163641f2;
                        ArrayList arrayList = new ArrayList();
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.V1)) {
                            String[] strArr = (String[]) new wk5.t(",").e(this.V1, 0).toArray(new String[0]);
                            arrayList.addAll(ph5.c0.i(Arrays.copyOf(strArr, strArr.length)));
                        }
                        ArrayList arrayList2 = this.X1;
                        int i27 = this.T1;
                        if (i27 == 2 || i27 == 3) {
                            if (arrayList2 != null) {
                                try {
                                    Iterator it = arrayList2.iterator();
                                    size = 0;
                                    while (it.hasNext()) {
                                        List listJ = ((kz2.b) lz2.a.a()).j((String) it.next());
                                        size += listJ != null ? listJ.size() : 0;
                                    }
                                } catch (Throwable th6) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TextStatus.TextStatusEditActivity", th6, "getVisibilityRangeDetails failed", new Object[0]);
                                }
                            } else {
                                size = 0;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("tag_count", arrayList2 != null ? arrayList2.size() : 0);
                            jSONObject.put("tag_uv", size);
                            jSONObject.put("contact_uv", arrayList.size());
                            String string = jSONObject.toString();
                            kotlin.jvm.internal.o.f(string, "toString(...)");
                            strR = wk5.i0.r(string, ",", ";", false);
                        }
                        h2Var2.E1 = strR;
                        p64.q0 q0Var = p64.q0.f325403a;
                        int i28 = this.T1;
                        if (i28 != 0) {
                            if (i28 == 1) {
                                i18 = 1;
                            } else if (i28 != 2) {
                                if (i28 == 3) {
                                    i19 = 4;
                                }
                            }
                            i19 = i18;
                        }
                        h2Var2.D1 = i19;
                        break;
                    }
                }
                break;
            case 6:
                this.f163651l2 = "";
                if (intent != null && i17 == -1) {
                    ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_select_video_list");
                    String stringExtra6 = intent.getStringExtra("K_SEGMENTVIDEOPATH");
                    if ((stringArrayListExtra2 != null && stringArrayListExtra2.size() > 0) || !com.tencent.mm.sdk.platformtools.x8.K0(stringExtra6)) {
                        if (stringArrayListExtra2 == null || stringArrayListExtra2.size() <= 0) {
                            str = "";
                        } else {
                            String str3 = stringArrayListExtra2.get(0);
                            kotlin.jvm.internal.o.d(str3);
                            str = str3;
                        }
                        this.f163651l2 = str;
                        if (!(stringExtra6 == null || wk5.n0.K(stringExtra6))) {
                            strL = stringExtra6;
                        } else if (stringArrayListExtra2 != null && stringArrayListExtra2.size() > 0) {
                            strL = stringArrayListExtra2.get(0);
                        }
                        String stringExtra7 = intent.getStringExtra("KSEGMENTVIDEOTHUMBPATH");
                        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra7) || !com.tencent.mm.vfs.w6.k(stringExtra7)) {
                            stringExtra7 = S6(strL);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "video path %s thumb path %s and %s %s ", strL, stringExtra7, Long.valueOf(com.tencent.mm.vfs.w6.l(strL)), Long.valueOf(com.tencent.mm.vfs.w6.l(stringExtra7)));
                        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO");
                        if (captureDataManager$CaptureVideoNormalModel != null) {
                            z80.e eVar3 = (z80.e) bv4.n0.c(z80.e.class);
                            AppCompatActivity context3 = getContext();
                            kotlin.jvm.internal.o.f(context3, "getContext(...)");
                            e64.h2 h2Var3 = (e64.h2) ((y80.e) eVar3).ya(context3, 8, e64.h2.class);
                            if (h2Var3 != null) {
                                Object objB = captureDataManager$CaptureVideoNormalModel.a().b("KEY_ORIGIN_MEDIA_DURATION_MS_LONG", 0L);
                                kotlin.jvm.internal.o.f(objB, "getReportValue(...)");
                                h2Var3.f219133o = ((Number) objB).longValue();
                            }
                        }
                        L6(2, strL, stringExtra7);
                        break;
                    } else {
                        ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("key_select_image_list");
                        if (stringArrayListExtra3 != null && stringArrayListExtra3.size() != 0) {
                            L6(1, stringArrayListExtra3.get(0), "");
                            break;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "no image selected", null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                if (i17 == -1 && intent != null) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("KSEGMENTMEDIAINFO");
                    kotlin.jvm.internal.o.d(parcelableExtra);
                    CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel2 = (CaptureDataManager$CaptureVideoNormalModel) parcelableExtra;
                    L6(2, captureDataManager$CaptureVideoNormalModel2.f146447e, captureDataManager$CaptureVideoNormalModel2.f146448f);
                    break;
                }
                break;
            case 8:
                if (i17 == -1 && intent != null && (byteArrayExtra = intent.getByteArrayExtra("SELECT_OBJECT")) != null) {
                    FinderObject finderObject = new FinderObject();
                    finderObject.parseFrom(byteArrayExtra);
                    z80.e eVar4 = (z80.e) bv4.n0.c(z80.e.class);
                    AppCompatActivity context4 = getContext();
                    kotlin.jvm.internal.o.f(context4, "getContext(...)");
                    e64.h2 h2Var4 = (e64.h2) ((y80.e) eVar4).ya(context4, 8, e64.h2.class);
                    if (h2Var4 != null) {
                        h2Var4.G++;
                        StringBuilder sb6 = new StringBuilder();
                        String str4 = h2Var4.Z;
                        sb6.append(str4 != null ? str4 : "");
                        String str5 = h2Var4.Z;
                        if (str5 == null || wk5.n0.K(str5)) {
                            str2 = com.tencent.mm.plugin.finder.gallery.b0.f105517b;
                        } else {
                            str2 = ";" + com.tencent.mm.plugin.finder.gallery.b0.f105517b;
                        }
                        sb6.append(str2);
                        h2Var4.Z = sb6.toString();
                    }
                    pp2.i5 i5Var = (pp2.i5) bv4.n0.c(pp2.i5.class);
                    FinderContact contact = finderObject.getContact();
                    ((com.tencent.mm.plugin.finder.service.t1) i5Var).getClass();
                    b32.s1 s1VarH = contact != null ? b32.d.h(contact, null, false, 3, null) : null;
                    M6();
                    pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
                    String strG0 = s1VarH != null ? s1VarH.G0() : null;
                    strR = s1VarH != null ? s1VarH.getAvatarUrl() : null;
                    long id6 = finderObject.getId();
                    ((dz0.w6) f5Var).getClass();
                    e64.o0 o0Var = com.tencent.mm.plugin.finder.assist.r7.f97042a.j(strG0, strR, id6, finderObject, null).f218980d.f219018g;
                    e64.o0 topicInfo = V6().f219018g;
                    kotlin.jvm.internal.o.f(topicInfo, "topicInfo");
                    L7(topicInfo, o0Var);
                    M7();
                    I7();
                    ((m64.d) d05.z.f207384a.a(this).a(m64.d.class)).f302897h = true;
                    break;
                }
                break;
            case 9:
                if (i17 == -1 && intent != null) {
                    Parcelable parcelableExtra2 = intent.getParcelableExtra("KSEGMENTMEDIAINFO");
                    kotlin.jvm.internal.o.d(parcelableExtra2);
                    CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel3 = (CaptureDataManager$CaptureVideoNormalModel) parcelableExtra2;
                    L6(2, captureDataManager$CaptureVideoNormalModel3.f146447e, captureDataManager$CaptureVideoNormalModel3.f146448f);
                    if (!this.A1) {
                        Editable text = Z6().getText();
                        if (!(text == null || text.length() == 0) && !this.I1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "compress video to show keyboard", null);
                            rd5.u0 u0Var = rd5.t0.f344539d;
                            e9 e9Var = new e9(this);
                            rd5.t0 t0Var = (rd5.t0) u0Var;
                            t0Var.getClass();
                            t0Var.z(e9Var, 200L, false);
                            break;
                        }
                    }
                }
                break;
            case 10:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "intent " + intent, null);
                if (intent != null) {
                    String stringExtra8 = intent.getStringExtra("get_poi_name");
                    String stringExtra9 = intent.getStringExtra("get_city");
                    float floatExtra = intent.getFloatExtra("get_lat", -1000.0f);
                    float floatExtra2 = intent.getFloatExtra("get_lng", -1000.0f);
                    String stringExtra10 = intent.getStringExtra("get_poi_classify_id");
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (stringExtra10 == null) {
                        stringExtra10 = "";
                    }
                    V6().f219027s = stringExtra10;
                    e64.b0 b0VarV6 = V6();
                    if (stringExtra8 == null) {
                        stringExtra8 = "";
                    }
                    b0VarV6.f219028t = stringExtra8;
                    V6().Q = stringExtra9 != null ? stringExtra9 : "";
                    V6().f219016e = floatExtra;
                    V6().f219015d = floatExtra2;
                }
                K7();
                break;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "onAttachedToWindow() called", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0249 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x024a  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity.onBackPressed():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:411:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x099a  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x09de  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x09e2  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x09e4  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x09e7  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x0a61  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x0ced  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r35) throws android.content.res.Resources.NotFoundException, java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 3329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        G7();
        super.onDestroy();
        dead();
        O6();
        ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).aa(this.P1, this.Q1);
        f163632s2 = null;
        this.f163677x1 = null;
        dead();
        EmojiPanelInputComponent emojiPanelInputComponent = this.f163640f;
        if (emojiPanelInputComponent != null) {
            emojiPanelInputComponent.getSmileyPanel();
        }
        if (this.C1) {
            p64.i.a().u();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        y64.b player;
        super.hideVKB();
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3Var = this.f163674w1;
        if (z3Var != null) {
            z3Var.d();
        }
        StringBuilder sb6 = new StringBuilder("[onPause] ");
        sb6.append(this.G == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", sb6.toString(), null);
        y45.r rVar = this.G;
        if (rVar != null && rVar.f429916d) {
            rVar.h();
            rVar.f();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163680y1;
        if (mMTPEffectVideoLayout != null && (player = mMTPEffectVideoLayout.getPlayer()) != null) {
            y64.b.h(player, false, false, 3, null);
        }
        com.tencent.mm.ui.widget.dialog.c4 c4Var = this.H1;
        if (c4Var != null) {
            c4Var.cancel();
        }
        this.H1 = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        if (grantResults.length == 0) {
            return;
        }
        if (i16 == 64 && grantResults[0] == 0) {
            y7();
            return;
        }
        if (i16 == 18) {
            if (grantResults[0] == 0) {
                i7();
                super.onRequestPermissionsResult(i16, permissions, grantResults);
            } else {
                int i17 = kotlin.jvm.internal.o.b("android.permission.CAMERA", permissions[0]) ? R.string.hh8 : R.string.hhn;
                if (grantResults[0] != 0) {
                    tw4.e1.B(this, getString(i17), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new q9(this), r9.f164299d);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        y64.b player;
        super.onResume();
        com.tencent.mm.ui.tools.z3 z3Var = this.f163674w1;
        if (z3Var != null) {
            z3Var.e();
        }
        y45.r rVar = this.G;
        if (rVar != null && !rVar.f429916d) {
            rVar.i();
            rVar.g();
        }
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f163680y1;
        if (mMTPEffectVideoLayout != null && (player = mMTPEffectVideoLayout.getPlayer()) != null) {
            ((y64.v) player).O();
        }
        I7();
        e64.h2 h2Var = (e64.h2) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this, 8, e64.h2.class);
        if (h2Var != null) {
            try {
                String str = h2Var.A1;
                JSONArray jSONArray = str == null || str.length() == 0 ? new JSONArray() : new JSONArray(h2Var.A1);
                JSONObject jSONObject = new JSONObject();
                oy0.e eVar = oy0.f.f323081a;
                eVar.d(jSONObject, "iconid", V6().f219018g.f219264e, false);
                e64.o1 o1VarJ = p64.i.a().j(V6().f219018g.f219264e);
                eVar.d(jSONObject, "icontype", Integer.valueOf(o1VarJ != null ? o1VarJ.f219281g : 0), false);
                int i16 = this.D1 ? 1 : 2;
                int i17 = this.E1 ? 1 : 2;
                eVar.d(jSONObject, "isfreq", Integer.valueOf(i16), false);
                eVar.d(jSONObject, "is_rcmd", Integer.valueOf(i17), false);
                jSONArray.put(jSONObject);
                String string = jSONArray.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                Pattern patternCompile = Pattern.compile(",");
                kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                String strReplaceAll = patternCompile.matcher(string).replaceAll(";");
                kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
                h2Var.A1 = strReplaceAll;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TextStatus.TextStatusEditActivity", e16, "updateIconSelectionsForReport , iconSelections", new Object[0]);
            }
        }
        SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
        if (qy1.d.g().j("clicfg_text_status_do_not_disturb_mode_feature_and", "0", false, false).equals("1") && kotlin.jvm.internal.o.b(V6().f219018g.f219264e, "1065")) {
            if (rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_DND_TIPS_EDUCATION_INT, 0) == 0) {
                Z6().postDelayed(new t9(this), 100L);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            com.tencent.mm.ui.tools.z3 z3Var = this.f163674w1;
            if (z3Var != null) {
                z3Var.e();
                return;
            }
            return;
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f163674w1;
        if (z3Var2 != null) {
            z3Var2.d();
        }
    }

    public final void p7() {
        ChatFooterPanel smileyPanel;
        View viewFindViewById;
        if (this.f163682z1 >= 1) {
            Editable text = Z6().getText();
            kotlin.jvm.internal.o.f(text, "getText(...)");
            if (text.length() > 0) {
                EmojiPanelInputComponent emojiPanelInputComponent = this.f163640f;
                if (emojiPanelInputComponent != null) {
                    emojiPanelInputComponent.setSmileySendButtonEnable(true);
                }
            } else {
                EmojiPanelInputComponent emojiPanelInputComponent2 = this.f163640f;
                if (emojiPanelInputComponent2 != null) {
                    emojiPanelInputComponent2.setSmileySendButtonEnable(false);
                }
            }
            EmojiPanelInputComponent emojiPanelInputComponent3 = this.f163640f;
            if (emojiPanelInputComponent3 != null) {
                emojiPanelInputComponent3.setMMEditText(Z6());
            }
            EmojiPanelInputComponent emojiPanelInputComponent4 = this.f163640f;
            if (emojiPanelInputComponent4 != null) {
                emojiPanelInputComponent4.setVisibility(4);
            }
            EmojiPanelInputComponent emojiPanelInputComponent5 = this.f163640f;
            if (emojiPanelInputComponent5 != null) {
                emojiPanelInputComponent5.setInputComponentListener(this);
            }
            EmojiPanelInputComponent emojiPanelInputComponent6 = this.f163640f;
            if (emojiPanelInputComponent6 != null && (viewFindViewById = emojiPanelInputComponent6.findViewById(R.id.hwk)) != null) {
                viewFindViewById.setBackgroundColor(getResources().getColor(R.color.BW_93));
            }
            EmojiPanelInputComponent emojiPanelInputComponent7 = this.f163640f;
            if (emojiPanelInputComponent7 != null && (smileyPanel = emojiPanelInputComponent7.getSmileyPanel()) != null) {
                smileyPanel.p(this.f163682z1 >= 3, false);
                smileyPanel.o(this.f163682z1 >= 3, false);
                smileyPanel.setShowStore(this.f163682z1 >= 2);
                smileyPanel.setShowSearch(this.f163682z1 >= 2);
                Object objL = rg0.j1.u().d().l(2, null);
                kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.String");
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                smileyPanel.setTalkerName((String) objL);
                int i16 = ChatFooterPanel.f179466e;
                smileyPanel.setEntranceScene(101);
                smileyPanel.setCallback(new p8(this));
            }
        } else {
            EmojiPanelInputComponent emojiPanelInputComponent8 = this.f163640f;
            if (emojiPanelInputComponent8 != null) {
                emojiPanelInputComponent8.setVisibility(4);
            }
            EmojiPanelInputComponent emojiPanelInputComponent9 = this.f163640f;
            if (emojiPanelInputComponent9 != null) {
                emojiPanelInputComponent9.setVisibility(8);
            }
            com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(this);
            this.f163674w1 = z3Var;
            z3Var.f197543b = this;
        }
        Object value = ((oh5.n) this.M).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((View) value).setOnClickListener(new q8(this));
        Object value2 = ((oh5.n) this.L).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((View) value2).setOnClickListener(new r8(this));
    }

    public final void q7() {
        TextPaint paint;
        String str = V6().f219018g.f219264e;
        if (!(str == null || wk5.n0.K(str))) {
            D7(p64.i.a().m(V6().f219018g));
        }
        TextView textView = this.f163642g;
        if (textView == null || (paint = textView.getPaint()) == null) {
            return;
        }
        oj.p0(paint);
    }

    public final void r7() {
        String string;
        if (this.f163666s1 == 1) {
            b64.f fVarR6 = R6();
            String str = fVarR6 != null ? fVarR6.field_visibilityInfo : null;
            String str2 = "";
            if (TextUtils.isEmpty(str) || str == null) {
                b64.f fVarC = r44.f0.f341985a.H().c(tf1.a.a());
                if (fVarC != null && (string = Long.valueOf(fVarC.systemRowid).toString()) != null) {
                    str2 = string;
                }
                Object value = ((oh5.n) f163630q2).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                String string2 = ((com.tencent.mm.sdk.platformtools.r4) value).getString(f163631r2, "error_default_string");
                SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
                boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("StatusPermissionNoChange", 0) == 1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "isChangeDevice: lastStatusId:" + string2 + " systemRowId:" + str2 + " switch:" + z16, null);
                this.f163643g2 = !kotlin.jvm.internal.o.b(string2, str2) && z16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "initVisibility: isChangeDevice\uff1a" + this.f163643g2, null);
                if (this.f163643g2) {
                    View view = this.vVisibility;
                    if (view == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "initVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "initVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                View view2 = this.vVisibility;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "initVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "initVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.T1 = jSONObject.optInt("mLabelRangeindex");
                    String strOptString = jSONObject.optString("mLabelNameList");
                    kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                    this.U1 = strOptString;
                    String strOptString2 = jSONObject.optString("mOtherUserNameList");
                    kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                    this.V1 = strOptString2;
                    String strOptString3 = jSONObject.optString("mChatRoomNameList");
                    kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
                    this.W1 = strOptString3;
                    boolean zS7 = s7();
                    ArrayList arrayList3 = this.X1;
                    if (zS7 && jSONObject.has("mLabelIdListString")) {
                        arrayList3.clear();
                        arrayList3.addAll(com.tencent.mm.sdk.platformtools.x8.O1(jSONObject.optString("mLabelIdListString"), ","));
                    }
                    m64.d dVar = (m64.d) d05.z.f207384a.a(this).a(m64.d.class);
                    int i16 = this.T1;
                    String str3 = this.U1;
                    String str4 = this.V1;
                    m64.g gVar = dVar.f302896g;
                    gVar.f302901a = i16;
                    if (str3 == null) {
                        str3 = "";
                    }
                    gVar.f302902b = str3;
                    gVar.f302903c = arrayList3 == null ? new ArrayList() : arrayList3;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    gVar.f302904d = str2;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "initVisibility: group visibleState:%d has:%s ,mLabelIdList :%s", Integer.valueOf(this.T1), Boolean.valueOf(jSONObject.has("mLabelIdListString")), arrayList3);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TextStatus.TextStatusEditActivity", th6, "initVisibility failed", new Object[0]);
                }
                View view3 = this.vVisibility;
                if (view3 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "initVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "initVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        } else {
            View view4 = this.vVisibility;
            if (view4 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "initVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "initVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        u7();
        E7(this.T1);
    }

    public final boolean s7() {
        return ((Boolean) this.B1.getValue()).booleanValue();
    }

    public final void setBtnBack(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.btnBack = view;
    }

    public final void setBtnOk(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.btnOk = view;
    }

    public final void setBtnTag(View view) {
        this.btnTag = view;
    }

    public final void setEditLayout(View view) {
        this.editLayout = view;
    }

    public final void setFakePic(View view) {
        this.fakePic = view;
    }

    public final void setIconCamera(View view) {
        this.iconCamera = view;
    }

    public final void setIconPoi(View view) {
        this.iconPoi = view;
    }

    public final void setIconText(View view) {
        this.iconText = view;
    }

    public final void setIconVisibility(View view) {
        this.iconVisibility = view;
    }

    public final void setLayoutBlurOption(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.layoutBlurOption = view;
    }

    public final void setLayoutEditDesc(View view) {
        this.layoutEditDesc = view;
    }

    public final void setLayoutEditToolContainer(View view) {
        this.layoutEditToolContainer = view;
    }

    public final void setLayoutTopicEdit(View view) {
        this.layoutTopicEdit = view;
    }

    public final void setVPoi(View view) {
        this.vPoi = view;
    }

    public final void setVVisibility(View view) {
        this.vVisibility = view;
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(m64.d.class);
        set.add(m64.f.class);
    }

    public final boolean t7() {
        return (rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_EDUCATION_FLAG_INT, 1) == 1) && !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_NEW_TIPS_SHOW_BOOLEAN, false);
    }

    public final void u7() {
        LinkedList linkedList = this.f163639e2;
        linkedList.clear();
        this.f163641f2 = 0;
        int i16 = this.T1;
        if (i16 == 1) {
            this.f163641f2 = 0 | 256;
        } else if (i16 == 2) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.V1)) {
                String[] strArr = (String[]) new wk5.t(",").e(this.V1, 0).toArray(new String[0]);
                linkedList.addAll(ph5.c0.i(Arrays.copyOf(strArr, strArr.length)));
                this.f163641f2 |= 32;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.U1)) {
                this.f163641f2 |= 64;
            }
            if (this.Y1) {
                this.f163641f2 |= 128;
            }
        } else if (i16 == 3) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.V1)) {
                String[] strArr2 = (String[]) new wk5.t(",").e(this.V1, 0).toArray(new String[0]);
                linkedList.addAll(ph5.c0.i(Arrays.copyOf(strArr2, strArr2.length)));
                this.f163641f2 |= 8;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.U1)) {
                this.f163641f2 |= 16;
            }
            if (this.Y1) {
                this.f163641f2 |= 4;
            }
        }
        StringBuilder sb6 = new StringBuilder("loadVisibility: usernames size=");
        sb6.append(linkedList.size());
        sb6.append(", rangeSource=");
        int i17 = this.f163641f2;
        wk5.a.a(2);
        String string = Integer.toString(i17, 2);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", sb6.toString(), null);
    }

    public final String v7(String str) {
        if (str == null || wk5.n0.K(str)) {
            return "";
        }
        String strReplaceAll = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n\n");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String w7(String str) {
        if (str == null || wk5.n0.K(str)) {
            return "";
        }
        String strReplaceAll = Pattern.compile("^[\n]+|[\n]+$").matcher(str).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final void x7() {
        String string;
        String string2;
        String string3;
        s44.o0 o0Var;
        s44.h0 h0Var = this.f163647i2;
        if (kotlin.jvm.internal.o.b((h0Var == null || (o0Var = ((h64.v0) h0Var).f259486e) == null) ? null : o0Var.g(), "2")) {
            m00.i0 i0Var = (m00.i0) bv4.n0.c(m00.i0.class);
            oh5.l[] lVarArr = new oh5.l[3];
            ux1.i iVar = ux1.o.f376758a;
            ConcurrentHashMap concurrentHashMap = ux1.o.P;
            Object obj = concurrentHashMap.get("share_scene");
            String str = "";
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            lVarArr[0] = new oh5.l("share_scene", string);
            Object obj2 = concurrentHashMap.get("live_id");
            if (obj2 == null || (string2 = obj2.toString()) == null) {
                string2 = "";
            }
            lVarArr[1] = new oh5.l("liveid", string2);
            Object obj3 = concurrentHashMap.get("feed_id");
            if (obj3 != null && (string3 = obj3.toString()) != null) {
                str = string3;
            }
            lVarArr[2] = new oh5.l("feedid", str);
            ((f12.y0) i0Var).fa(true, ph5.c1.h(lVarArr));
        }
    }

    public final void y7() {
        Intent intent = new Intent();
        String str = V6().f219027s;
        if (!(str == null || wk5.n0.K(str))) {
            intent.putExtra("get_poi_classify_id", V6().f219027s);
        }
        intent.putExtra("get_lat", V6().f219016e);
        intent.putExtra("get_lng", V6().f219015d);
        intent.putExtra("show_distance", true);
        intent.putExtra("near_life_scene", 1);
        oq4.l.n(getContext(), "nearlife", "com.tencent.mm.plugin.nearlife.ui.CheckInLifeUI", intent, 10);
        com.tencent.mm.plugin.report.service.c1.e(12, 10);
    }

    @Override // a45.e
    public void z0(String str) {
        String string = getString(R.string.ith);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        F7(string);
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
        if (h2Var != null) {
            h2Var.A++;
        }
    }

    public final void z7() {
        h7().setImageResource(this.f163672v1);
        h7().setVisibility(0);
        Object value = ((oh5.n) this.B).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((ImageView) value).setVisibility(0);
        FrameLayout frameLayout = this.D;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        View viewB7 = b7();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewB7, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "setDefBackGround", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB7.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB7, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity", "setDefBackGround", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
