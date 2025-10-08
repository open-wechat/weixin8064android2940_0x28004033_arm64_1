package a75;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonFastManagementStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.view.popview.EmojiPopView;

/* loaded from: classes10.dex */
public final class o extends b implements c65.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f1513d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1514e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1515f;

    /* renamed from: g, reason: collision with root package name */
    public final WindowManager f1516g;

    /* renamed from: h, reason: collision with root package name */
    public EmojiPopView f1517h;

    /* renamed from: i, reason: collision with root package name */
    public View f1518i;

    public o(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f1513d = context;
        this.f1514e = i16;
        this.f1515f = "MicroMsg.PreviewRelativeEmotionPopupHelper";
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f1516g = (WindowManager) systemService;
    }

    @Override // a75.b
    public boolean a(View anchor, Object obj) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (!(obj instanceof EmojiInfo) || !anchor.isEnabled()) {
            return false;
        }
        this.f1518i = anchor;
        anchor.setPressed(true);
        e(anchor, obj);
        return true;
    }

    @Override // a75.b
    public void b(View anchor, Object obj) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        anchor.setPressed(true);
        if (kotlin.jvm.internal.o.b(this.f1518i, anchor)) {
            return;
        }
        View view = this.f1518i;
        if (view != null) {
            view.setPressed(false);
        }
        this.f1518i = anchor;
        e(anchor, obj);
    }

    @Override // a75.b
    public void c() {
        View view = this.f1518i;
        if (view == null) {
            return;
        }
        view.setPressed(false);
    }

    public final void d() {
        m2.j(this.f1515f, "removePopup: " + this.f1517h, null);
        View view = this.f1518i;
        if (view != null) {
            view.setPressed(false);
        }
        this.f1518i = null;
        EmojiPopView emojiPopView = this.f1517h;
        if (emojiPopView != null) {
            this.f1516g.removeView(emojiPopView);
        }
        this.f1517h = null;
    }

    @Override // c65.a
    public void dead() {
        d();
    }

    public final void e(View view, Object obj) {
        if (!(obj instanceof EmojiInfo) || !view.isEnabled()) {
            EmojiPopView emojiPopView = this.f1517h;
            if (emojiPopView == null) {
                return;
            }
            emojiPopView.setVisibility(8);
            return;
        }
        int i16 = this.f1514e;
        if (i16 == 2 || i16 == 3 || i16 == 4) {
            EmoticonFastManagementStruct emoticonFastManagementStruct = iq.f.f271885b;
            emoticonFastManagementStruct.f53288f = emoticonFastManagementStruct.b("Pid", ((EmojiInfo) obj).field_groupId, true);
        }
        iq.f fVar = iq.f.f271884a;
        fVar.b(i16);
        EmoticonFastManagementStruct emoticonFastManagementStruct2 = iq.f.f271885b;
        EmojiInfo emojiInfo = (EmojiInfo) obj;
        emoticonFastManagementStruct2.f53289g = emoticonFastManagementStruct2.b("Md5", emojiInfo.getMd5(), true);
        fVar.a(1);
        view.setPressed(true);
        EmojiPopView emojiPopView2 = this.f1517h;
        WindowManager windowManager = this.f1516g;
        if (emojiPopView2 == null) {
            EmojiPopView emojiPopView3 = new EmojiPopView(this.f1513d, null);
            this.f1517h = emojiPopView3;
            emojiPopView3.setOnDismissCallback(new m(this));
            EmojiPopView emojiPopView4 = this.f1517h;
            windowManager.addView(emojiPopView4, emojiPopView4 != null ? emojiPopView4.getWindowLayoutParams() : null);
            EmojiPopView emojiPopView5 = this.f1517h;
            if (emojiPopView5 != null) {
                emojiPopView5.setVisibility(4);
            }
        } else {
            emojiPopView2.d(view);
            EmojiPopView emojiPopView6 = this.f1517h;
            windowManager.updateViewLayout(emojiPopView6, emojiPopView6 != null ? emojiPopView6.getWindowLayoutParams() : null);
        }
        EmojiPopView emojiPopView7 = this.f1517h;
        if (emojiPopView7 != null) {
            emojiPopView7.post(new n(this, view));
        }
        EmojiPopView emojiPopView8 = this.f1517h;
        if (emojiPopView8 != null) {
            emojiPopView8.setEmojiInfo(emojiInfo);
        }
        EmojiPopView emojiPopView9 = this.f1517h;
        if (emojiPopView9 != null) {
            emojiPopView9.setPopupType(i16);
        }
    }
}
