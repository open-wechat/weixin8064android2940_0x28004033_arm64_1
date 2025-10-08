package com.tencent.mm.plugin.textstatus.ui;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.drawable.TransitionDrawable;
import android.os.ResultReceiver;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StatusExptSwitchChangeEvent;
import com.tencent.mm.autogen.events.StatusIconConfigUpdateEvent;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@tw4.a(35)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Ly45/v;", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/l5", "com/tencent/mm/plugin/textstatus/ui/m5", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TextStatusDoWhatActivityV2 extends MMSecDataActivity implements y45.v {

    /* renamed from: w1 */
    public static final l5 f163595w1 = new l5(null);
    public MMEditText D;
    public View E;
    public WeImageView F;
    public ImageView G;
    public View H;
    public View I;

    /* renamed from: J */
    public View f163596J;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public boolean U;
    public long V;
    public final TextStatusDoWhatActivityV2$statusExptSwitchChangeEventListener$1 X;
    public final TextStatusDoWhatActivityV2$configUpdateListener$1 Y;
    public final ArrayList Z;

    /* renamed from: f */
    public WxRecyclerView f163598f;

    /* renamed from: g */
    public TextView f163599g;

    /* renamed from: h */
    public ViewGroup f163600h;

    /* renamed from: i */
    public boolean f163601i;

    /* renamed from: l1 */
    public final v6 f163602l1;

    /* renamed from: n */
    public a64.d f163604n;

    /* renamed from: o */
    public s44.d1 f163605o;

    /* renamed from: p0 */
    public HashMap f163607p0;

    /* renamed from: p1 */
    public final u6 f163608p1;

    /* renamed from: q1 */
    public final int f163610q1;

    /* renamed from: r1 */
    public View f163612r1;

    /* renamed from: s1 */
    public EditText f163614s1;

    /* renamed from: t1 */
    public WeImageView f163616t1;

    /* renamed from: u1 */
    public final m5 f163618u1;

    /* renamed from: v1 */
    public View f163620v1;

    /* renamed from: x */
    public yr.a4 f163622x;

    /* renamed from: x0 */
    public final w6 f163623x0;

    /* renamed from: y */
    public com.tencent.mm.plugin.appbrand.service.n4 f163624y;

    /* renamed from: y0 */
    public final x6 f163625y0;

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f163597e = kotlinx.coroutines.y0.b();

    /* renamed from: m */
    public String f163603m = "";

    /* renamed from: p */
    public boolean f163606p = true;

    /* renamed from: q */
    public final oh5.g f163609q = oh5.h.a(new o5(this));

    /* renamed from: r */
    public final oh5.g f163611r = oh5.h.a(new d7(this));

    /* renamed from: s */
    public final oh5.g f163613s = oh5.h.a(new t5(this));

    /* renamed from: t */
    public final oh5.g f163615t = oh5.h.a(new q5(this));

    /* renamed from: u */
    public final String f163617u = "wxb1320569c2a2b6d2";

    /* renamed from: v */
    public final String f163619v = "pages/emoji-panel/emoji-panel.html";

    /* renamed from: w */
    public final String f163621w = "gh_8672f34b4389@app";

    /* renamed from: z */
    public final String f163626z = "config";
    public final String A = "key_from_scene";
    public final String B = "from_custom_status_icon_experiment";
    public final oh5.g C = oh5.h.a(new e7(this));
    public final oh5.g K = oh5.h.a(new y6(this));
    public final oh5.g L = oh5.h.a(new p6(this));
    public final oh5.g M = oh5.h.a(new f7(this));
    public final oh5.g N = oh5.h.a(w5.f164418d);
    public String P = "userdefine";
    public final long W = 150;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivityV2$statusExptSwitchChangeEventListener$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivityV2$configUpdateListener$1] */
    public TextStatusDoWhatActivityV2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.X = new IListener<StatusExptSwitchChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivityV2$statusExptSwitchChangeEventListener$1
            {
                this.__eventId = -926402883;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusExptSwitchChangeEvent event = (StatusExptSwitchChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                String str = event.f52205g.f214187a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "statusExptSwitchChangeEventListener callback: %s", str);
                if (!str.equals("ACTION_NEED_HANDLE_LAST_RESP")) {
                    return false;
                }
                this.f163628d.S = true;
                return false;
            }
        };
        this.Y = new IListener<StatusIconConfigUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivityV2$configUpdateListener$1
            {
                this.__eventId = -1315263948;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusIconConfigUpdateEvent event = (StatusIconConfigUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f163627d;
                ((rd5.t0) rd5.t0.f344539d).B(new s5(event, textStatusDoWhatActivityV2));
                return false;
            }
        };
        this.Z = new ArrayList();
        this.f163623x0 = new w6(this);
        this.f163625y0 = new x6(this);
        this.f163602l1 = new v6();
        this.f163608p1 = new u6(this);
        this.f163610q1 = 10;
        this.f163618u1 = new m5(this);
    }

    public static final void L6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2, String str) {
        Button button;
        ImageView imageView;
        InputPanelLinearLayout inputPanelLinearLayout;
        e64.b0 b0Var;
        textStatusDoWhatActivityV2.f163612r1 = textStatusDoWhatActivityV2.findViewById(R.id.cp_);
        textStatusDoWhatActivityV2.f163620v1 = textStatusDoWhatActivityV2.findViewById(R.id.ovp);
        View view = textStatusDoWhatActivityV2.f163612r1;
        if (view != null) {
            p64.z0 z0Var = p64.z0.f325517a;
            s44.d1 d1Var = textStatusDoWhatActivityV2.f163605o;
            view.setBackgroundResource(z0Var.b((d1Var == null || (b0Var = d1Var.f218980d) == null) ? null : b0Var.f219032x));
        }
        View view2 = textStatusDoWhatActivityV2.f163612r1;
        float f16 = is4.a.f(textStatusDoWhatActivityV2.getContext(), R.dimen.cn);
        if (view2 != null) {
            view2.setOutlineProvider(new p64.z1(true, true, f16));
        }
        if (view2 != null) {
            view2.setClipToOutline(true);
        }
        View view3 = textStatusDoWhatActivityV2.f163612r1;
        textStatusDoWhatActivityV2.f163614s1 = view3 != null ? (EditText) view3.findViewById(R.id.cp8) : null;
        View view4 = textStatusDoWhatActivityV2.f163612r1;
        textStatusDoWhatActivityV2.f163616t1 = view4 != null ? (WeImageView) view4.findViewById(R.id.cp9) : null;
        p64.f.U(textStatusDoWhatActivityV2.T6(), textStatusDoWhatActivityV2.f163616t1, "userdefine", null, null, null, false, false, 124, null);
        View view5 = textStatusDoWhatActivityV2.f163612r1;
        if (view5 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view5, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "showCustomDialog", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "showCustomDialog", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view6 = textStatusDoWhatActivityV2.f163620v1;
        if (view6 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view6, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "showCustomDialog", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "showCustomDialog", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view7 = textStatusDoWhatActivityV2.f163620v1;
        if (view7 != null) {
            view7.setOnClickListener(z6.f164481d);
        }
        String str2 = textStatusDoWhatActivityV2.f163603m;
        if (str2.length() > 0) {
            EditText editText = textStatusDoWhatActivityV2.f163614s1;
            if (editText != null) {
                editText.setText(str2);
            }
            EditText editText2 = textStatusDoWhatActivityV2.f163614s1;
            if (editText2 != null) {
                editText2.setSelection(str2.length());
            }
        }
        textStatusDoWhatActivityV2.N6();
        EditText editText3 = textStatusDoWhatActivityV2.f163614s1;
        m5 m5Var = textStatusDoWhatActivityV2.f163618u1;
        if (editText3 != null) {
            editText3.removeTextChangedListener(m5Var);
        }
        EditText editText4 = textStatusDoWhatActivityV2.f163614s1;
        if (editText4 != null) {
            editText4.addTextChangedListener(m5Var);
        }
        View view8 = textStatusDoWhatActivityV2.f163612r1;
        if (view8 != null && (inputPanelLinearLayout = (InputPanelLinearLayout) view8.findViewById(R.id.cow)) != null) {
            inputPanelLinearLayout.a(textStatusDoWhatActivityV2);
        }
        View view9 = textStatusDoWhatActivityV2.f163612r1;
        if (view9 != null && (imageView = (ImageView) view9.findViewById(R.id.hkr)) != null) {
            imageView.setOnClickListener(new a7(textStatusDoWhatActivityV2));
        }
        View view10 = textStatusDoWhatActivityV2.f163612r1;
        if (view10 != null && (button = (Button) view10.findViewById(R.id.b0z)) != null) {
            button.setOnClickListener(new b7(textStatusDoWhatActivityV2, str));
        }
        View view11 = textStatusDoWhatActivityV2.f163612r1;
        textStatusDoWhatActivityV2.f163599g = view11 != null ? (TextView) view11.findViewById(R.id.oqc) : null;
        EditText editText5 = textStatusDoWhatActivityV2.f163614s1;
        if (editText5 != null) {
            editText5.requestFocus();
        }
        super.showVKB();
    }

    public static final void M6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) throws JSONException {
        View view;
        String string;
        Editable text;
        if (!textStatusDoWhatActivityV2.T6().x()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "showEmojiPanel: error expt", null);
            return;
        }
        if (System.currentTimeMillis() - textStatusDoWhatActivityV2.V <= textStatusDoWhatActivityV2.W) {
            return;
        }
        textStatusDoWhatActivityV2.V = System.currentTimeMillis();
        boolean z16 = textStatusDoWhatActivityV2.U;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "showEmojiPanel: isEmojiPanelShow:%s", Boolean.valueOf(z16));
            textStatusDoWhatActivityV2.X6();
            MMEditText mMEditText = textStatusDoWhatActivityV2.D;
            if (mMEditText != null) {
                mMEditText.requestFocus();
            }
            super.showVKB();
            return;
        }
        com.tencent.mm.plugin.appbrand.service.n4 n4Var = textStatusDoWhatActivityV2.f163624y;
        if (n4Var == null || (view = n4Var.getView()) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "showEmojiPanel:isSelectStatusIconMode:%s this.translationY:%s", Boolean.FALSE, Float.valueOf(view.getTranslationY()));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "showEmojiPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "showEmojiPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (view.getTranslationY() == 0.0f) {
            return;
        }
        textStatusDoWhatActivityV2.U = true;
        MMEditText mMEditText2 = textStatusDoWhatActivityV2.D;
        if (mMEditText2 != null) {
            mMEditText2.setCursorVisible(false);
        }
        textStatusDoWhatActivityV2.S6().e();
        WeImageView weImageView = textStatusDoWhatActivityV2.F;
        if (weImageView != null) {
            if (!(weImageView.getRotation() == -90.0f)) {
                ObjectAnimator.ofFloat(weImageView, "rotation", 90.0f, -90.0f).setDuration(150L).start();
            }
        }
        View view2 = textStatusDoWhatActivityV2.H;
        oh5.g gVar = textStatusDoWhatActivityV2.C;
        if (view2 != null) {
            view2.setBackground((TransitionDrawable) ((oh5.n) gVar).getValue());
        }
        ((TransitionDrawable) ((oh5.n) gVar).getValue()).startTransition(150);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), 0.0f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.start();
        textStatusDoWhatActivityV2.hideVKB();
        com.tencent.mm.plugin.appbrand.service.n4 n4Var2 = textStatusDoWhatActivityV2.f163624y;
        kotlin.jvm.internal.o.d(n4Var2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppMeasurement.Param.TIMESTAMP, nt0.kc.c());
        MMEditText mMEditText3 = textStatusDoWhatActivityV2.D;
        if (mMEditText3 == null || (text = mMEditText3.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        jSONObject.put("current_text", string);
        ((com.tencent.mm.plugin.appbrand.s8) n4Var2).u("onRequestStatusEmojiPanelShow", jSONObject);
    }

    public static void O6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2, String str, boolean z16, boolean z17, int i16, Object obj) {
        s44.d1 d1Var;
        boolean z18 = (i16 & 2) != 0 ? false : z16;
        boolean z19 = (i16 & 4) != 0 ? false : z17;
        textStatusDoWhatActivityV2.getClass();
        StringBuilder sb6 = new StringBuilder("doClickIcon>> ");
        sb6.append(str);
        sb6.append(", isEnter=");
        sb6.append(textStatusDoWhatActivityV2.f163601i);
        sb6.append(", isFromRecentUse=");
        sb6.append(z18);
        sb6.append(", isFromCustomIconRecommend=");
        sb6.append(z19);
        sb6.append(", BreathAnimPlayCount=");
        s44.d1 d1Var2 = textStatusDoWhatActivityV2.f163605o;
        sb6.append(d1Var2 != null ? Integer.valueOf(d1Var2.K) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", sb6.toString(), null);
        if (!textStatusDoWhatActivityV2.f163601i) {
            Intent intent = new Intent();
            intent.putExtra("STATUS_TYPE_CUSTOM_TITLE", textStatusDoWhatActivityV2.f163603m);
            intent.putExtra("STATUS_TYPE_IMG", str);
            s44.d1 d1Var3 = textStatusDoWhatActivityV2.f163605o;
            intent.putExtra("ClkCustomIconCount", d1Var3 != null ? d1Var3.f218989p : 0);
            s44.d1 d1Var4 = textStatusDoWhatActivityV2.f163605o;
            intent.putExtra("CustomTitleTooLongCount", d1Var4 != null ? d1Var4.f218990q : 0);
            intent.putExtra("ACTION_NEED_HANDLE_LAST_RESP", textStatusDoWhatActivityV2.S);
            intent.putExtra("KEY_CLK_USER_DEFINE_ICON_COUNT", textStatusDoWhatActivityV2.Q);
            intent.putExtra("KEY_CLK_ADD_ICON_TO_CUSTOM_TITLE_COUNT", textStatusDoWhatActivityV2.R);
            intent.putExtra("KEY_IS_FROM_RECENT_STATUS", z18);
            intent.putExtra("KEY_IS_FROM_CUSTOM_ICON_RECOMMEND", z19);
            intent.putStringArrayListExtra("KEY_LAST_CUSTOM_ICON_RECOMMEND_LIST", new ArrayList<>(textStatusDoWhatActivityV2.U6().f309177i));
            s44.d1 d1Var5 = textStatusDoWhatActivityV2.f163605o;
            intent.putExtra("KEY_SWITCH_ICON_BREATH_ANIM_PLAY_COUNT", d1Var5 != null ? d1Var5.K : 0);
            textStatusDoWhatActivityV2.setResult(-1, intent);
            textStatusDoWhatActivityV2.f163606p = false;
            textStatusDoWhatActivityV2.finish();
            textStatusDoWhatActivityV2.getContext().overridePendingTransition(0, R.anim.dd);
            return;
        }
        s44.d1 d1Var6 = textStatusDoWhatActivityV2.f163605o;
        if (d1Var6 != null) {
            d1Var6.f218980d.f219018g.f219264e = str;
            d1Var = d1Var6;
        } else {
            d1Var = new s44.d1();
            d1Var.f218980d.f219018g.f219264e = str;
            d1Var.f218986m = 0L;
            d1Var.f218984h = "";
            d1Var.f218985i = 0L;
            d1Var.f218987n = 0;
            d1Var.f218988o = 0;
        }
        d1Var.B = textStatusDoWhatActivityV2.R;
        d1Var.A = textStatusDoWhatActivityV2.Q;
        d1Var.H = z18;
        d1Var.I = z19;
        d1Var.f218979J = textStatusDoWhatActivityV2.U6().f309177i;
        d1Var.K = d1Var6 != null ? d1Var6.K : 0;
        boolean zA = textStatusDoWhatActivityV2.T6().a(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "doClickIcon: iconId:" + str + " canCustomStatusTitle:" + zA, null);
        if (zA) {
            d1Var.f218980d.f219018g.f219268i = textStatusDoWhatActivityV2.f163603m;
        }
        TextStatusEditActivity.f163629p2.a(textStatusDoWhatActivityV2, d1Var, true, textStatusDoWhatActivityV2.S, (ResultReceiver) textStatusDoWhatActivityV2.getIntent().getParcelableExtra("CALLBACK"));
        rd5.u0 u0Var = rd5.t0.f344539d;
        u5 u5Var = new u5(textStatusDoWhatActivityV2);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(u5Var, 50L, false);
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (z16) {
            View view = this.f163612r1;
            Object layoutParams = view != null ? view.getLayoutParams() : null;
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i16;
                View view2 = this.f163612r1;
                if (view2 == null) {
                    return;
                }
                view2.setLayoutParams(marginLayoutParams);
                return;
            }
            return;
        }
        View view3 = this.f163612r1;
        Object layoutParams2 = view3 != null ? view3.getLayoutParams() : null;
        marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = 0;
            View view4 = this.f163612r1;
            if (view4 == null) {
                return;
            }
            view4.setLayoutParams(marginLayoutParams);
        }
    }

    public final void N6() {
        Editable text;
        CharSequence charSequenceQ0;
        View view = this.f163612r1;
        Button button = view != null ? (Button) view.findViewById(R.id.b0z) : null;
        if (button == null) {
            return;
        }
        EditText editText = this.f163614s1;
        button.setEnabled(((editText == null || (text = editText.getText()) == null || (charSequenceQ0 = wk5.n0.q0(text)) == null) ? 0 : charSequenceQ0.length()) > 0);
    }

    public final boolean P6() {
        Editable text;
        MMEditText mMEditText = this.D;
        if (mMEditText != null) {
            return mMEditText != null && (text = mMEditText.getText()) != null && (wk5.n0.K(text) ^ true);
        }
        return false;
    }

    public final void Q6() {
        CustomStatusView customStatusViewS6;
        View view;
        this.T = false;
        boolean z16 = S6().isExpand;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "foldCustomStatusPanel: " + z16, null);
        if (z16 && (view = (customStatusViewS6 = S6()).f163473h) != null) {
            if (!customStatusViewS6.isExpand) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.CustomStatusView", "fold: is fold", null);
                return;
            }
            customStatusViewS6.isExpand = false;
            di5.a aVar = customStatusViewS6.foldListener;
            if (aVar != null) {
                aVar.invoke();
            }
            ViewGroup viewGroup = customStatusViewS6.f163477o;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ImageView imageView = customStatusViewS6.f163478p;
            if (imageView != null) {
                customStatusViewS6.h(imageView, 1.4f, 1.0f);
            }
            ViewGroup viewGroup2 = customStatusViewS6.f163480r;
            if (viewGroup2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroup2.animate();
                viewPropertyAnimatorAnimate.setDuration(customStatusViewS6.f163470e);
                viewPropertyAnimatorAnimate.setInterpolator(customStatusViewS6.f163471f);
                viewPropertyAnimatorAnimate.setUpdateListener(new f(customStatusViewS6, customStatusViewS6.mContext, view));
                viewPropertyAnimatorAnimate.start();
            }
            View view2 = customStatusViewS6.f163481s;
            if (view2 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/CustomStatusView", "fold", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/CustomStatusView", "fold", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final View R6() {
        Object value = ((oh5.n) this.f163609q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final CustomStatusView S6() {
        Object value = ((oh5.n) this.f163613s).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (CustomStatusView) value;
    }

    public final p64.f T6() {
        return (p64.f) ((oh5.n) this.N).getValue();
    }

    public final n64.e U6() {
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(context).a(n64.e.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (n64.e) c1VarA;
    }

    public final View V6() {
        Object value = ((oh5.n) this.f163611r).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void W6() {
        View view = this.f163612r1;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "hideCustomDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "hideCustomDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f163620v1;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "hideCustomDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2", "hideCustomDialog", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        EditText editText = this.f163614s1;
        if (editText != null) {
            editText.setText("");
        }
        hideVKB();
    }

    public final void X6() throws JSONException {
        View view;
        if (!T6().x()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "hideEmojiPanel: error expt", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.service.n4 n4Var = this.f163624y;
        if (n4Var == null || (view = n4Var.getView()) == null) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        Float fValueOf = Float.valueOf(view.getTranslationY());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "hideEmojiPanel: isSelectStatusIconMode:%s this.translationY:%s , stack:%s ", bool, fValueOf, new com.tencent.mm.sdk.platformtools.c4());
        if (view.getTranslationY() == 0.0f) {
            this.U = false;
            MMEditText mMEditText = this.D;
            if (mMEditText != null) {
                mMEditText.setCursorVisible(true);
            }
            MMEditText mMEditText2 = this.D;
            if (mMEditText2 != null) {
                mMEditText2.requestFocus();
            }
            WeImageView weImageView = this.F;
            if (weImageView != null) {
                if (!(weImageView.getRotation() == 90.0f)) {
                    ObjectAnimator.ofFloat(weImageView, "rotation", -90.0f, 90.0f).setDuration(150L).start();
                }
            }
            View view2 = this.H;
            oh5.g gVar = this.C;
            if (view2 != null) {
                view2.setBackground((TransitionDrawable) ((oh5.n) gVar).getValue());
            }
            ((TransitionDrawable) ((oh5.n) gVar).getValue()).reverseTransition(150);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, view.getHeight());
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat.setDuration(150L);
            objectAnimatorOfFloat.start();
            com.tencent.mm.plugin.appbrand.service.n4 n4Var2 = this.f163624y;
            kotlin.jvm.internal.o.d(n4Var2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppMeasurement.Param.TIMESTAMP, nt0.kc.c());
            ((com.tencent.mm.plugin.appbrand.s8) n4Var2).u("onRequestStatusEmojiPanelDismiss", jSONObject);
        }
    }

    public final HashMap Y6(ArrayList arrayList) {
        a64.d dVar;
        String str;
        String str2;
        if (arrayList.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c75.c cVar = (c75.c) it.next();
            if ((cVar instanceof a64.d) && (str = (dVar = (a64.d) cVar).f1452d) != null && (str2 = dVar.f1453e) != null) {
                map.put(str, str2);
            }
        }
        return map;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (this.f163606p) {
            if (this.f163601i) {
                f64.o.f226133a.e(this.f163605o, 3L);
                ResultReceiver resultReceiver = (ResultReceiver) ((oh5.n) this.f163615t).getValue();
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
            }
            Intent intent = new Intent();
            s44.d1 d1Var = this.f163605o;
            intent.putExtra("ClkCustomIconCount", d1Var != null ? d1Var.f218989p : 0);
            s44.d1 d1Var2 = this.f163605o;
            intent.putExtra("CustomTitleTooLongCount", d1Var2 != null ? d1Var2.f218990q : 0);
            intent.putStringArrayListExtra("KEY_LAST_CUSTOM_ICON_RECOMMEND_LIST", new ArrayList<>(U6().f309177i));
            s44.d1 d1Var3 = this.f163605o;
            intent.putExtra("KEY_SWITCH_ICON_BREATH_ANIM_PLAY_COUNT", d1Var3 != null ? d1Var3.K : 0);
            setResult(0, intent);
        }
        super.finish();
        getContext().overridePendingTransition(R.anim.p, R.anim.dd);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.m8v;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cza;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws JSONException {
        View view = this.f163612r1;
        boolean z16 = false;
        if (((view != null && view.getVisibility() == 0) || S6().isExpand) ? false : true) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "onBackPressed: exit", null);
            super.onBackPressed();
            return;
        }
        View view2 = this.f163612r1;
        if (view2 != null && view2.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            W6();
            return;
        }
        if (S6().isExpand) {
            this.P = "userdefine";
            ImageView imageView = this.G;
            if (imageView != null) {
                imageView.setImageDrawable(null);
            }
            MMEditText mMEditText = this.D;
            if (mMEditText != null) {
                mMEditText.setText("");
            }
            p64.f.U(T6(), this.G, this.P, null, null, null, false, false, 124, null);
            Q6();
            hideVKB();
            X6();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:258:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x052f  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivityV2.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.appbrand.service.n4 n4Var = this.f163624y;
        if (n4Var != null) {
            com.tencent.mm.plugin.appbrand.s8 s8Var = (com.tencent.mm.plugin.appbrand.s8) n4Var;
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(s8Var.f74045m);
            linkedList.addAll(((HashMap) s8Var.f74046n).values());
            Iterator it = linkedList.iterator();
            kotlin.jvm.internal.o.f(it, "traverseAll(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ge.n nVar = (ge.n) it.next();
                kotlin.jvm.internal.o.d(nVar);
                if (com.tencent.mm.plugin.appbrand.f1.a(s8Var, nVar) && nVar.o0() && !nVar.q0() && !nVar.R) {
                    Class[] EXCLUDE_PERSISTENT_RUNTIME_CLASS = AppBrandRuntimeContainerWC.C;
                    kotlin.jvm.internal.o.f(EXCLUDE_PERSISTENT_RUNTIME_CLASS, "EXCLUDE_PERSISTENT_RUNTIME_CLASS");
                    if (!ph5.z.E(EXCLUDE_PERSISTENT_RUNTIME_CLASS, nVar.getClass())) {
                        com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) nVar;
                        ViewParent parent = k6Var.f70478r.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(k6Var.f70478r);
                        }
                        nVar.Y0(s8Var.f74047o);
                        s8Var.f74045m.remove(nVar);
                        ((HashMap) s8Var.f74046n).remove(nVar.f70470m, nVar);
                        k6Var.y2(false);
                        k6Var.F2(com.tencent.mm.plugin.appbrand.h8.Stash);
                        if ((AppExplicitBackgroundOwner.INSTANCE.isBackground() || AppDeepBackgroundOwner.INSTANCE.isBackground() || ProcessExplicitBackgroundOwner.INSTANCE.isBackground()) && com.tencent.mm.sdk.platformtools.a3.q()) {
                            k6Var.e2();
                        } else {
                            com.tencent.mm.plugin.appbrand.v1.c(k6Var);
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "dispatchPause tid[%d], mDestroyed[%b]", Long.valueOf(Thread.currentThread().getId()), Boolean.valueOf(s8Var.f74041f));
            s8Var.f74040e = false;
            s8Var.f74041f = true;
            LinkedList linkedList2 = new LinkedList();
            linkedList2.addAll(s8Var.f74045m);
            linkedList2.addAll(((HashMap) s8Var.f74046n).values());
            s8Var.q();
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                AppBrandRuntime appBrandRuntime = (AppBrandRuntime) it5.next();
                appBrandRuntime.f70469l1 = false;
                s8Var.n(appBrandRuntime);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "performDestroy done", null);
        }
        if (this.f163622x != null) {
            yr.b4 b4Var = (yr.b4) bv4.n0.c(yr.b4.class);
            String str = this.f163617u;
            yr.a4 a4Var = this.f163622x;
            if (a4Var == null) {
                kotlin.jvm.internal.o.o("weAppDataCallback");
                throw null;
            }
            ((t51.s) b4Var).fa(str, a4Var);
        }
        dead();
        dead();
        if (this.S && this.f163606p) {
            p64.i.a().u();
        }
        kotlinx.coroutines.y0.e(this.f163597e, null, 1, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Object obj = this.f163624y;
        if (obj != null) {
            com.tencent.mm.plugin.appbrand.j5 j5Var = (com.tencent.mm.plugin.appbrand.j5) obj;
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "dispatchPause tid[%d], mResumed[%b]", Long.valueOf(Thread.currentThread().getId()), Boolean.valueOf(j5Var.f74040e));
            if (j5Var.f74040e) {
                j5Var.f74040e = false;
                j5Var.s(new com.tencent.mm.plugin.appbrand.h5(j5Var));
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Object obj = this.f163624y;
        if (obj != null) {
            com.tencent.mm.plugin.appbrand.j5 j5Var = (com.tencent.mm.plugin.appbrand.j5) obj;
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "dispatchResume tid[%d], mResumed[%b]", Long.valueOf(Thread.currentThread().getId()), Boolean.valueOf(j5Var.f74040e));
            if (j5Var.f74040e) {
                return;
            }
            j5Var.f74040e = true;
            j5Var.s(new com.tencent.mm.plugin.appbrand.g5(j5Var));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void showVKB() {
        super.showVKB();
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(n64.e.class);
        set.add(k64.d.class);
    }
}
