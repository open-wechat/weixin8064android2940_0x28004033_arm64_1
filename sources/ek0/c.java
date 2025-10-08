package ek0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.magicbrush.plugin.emoji.ui.MEHolderView;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;
import gk0.d;
import gk0.e;
import j23.c0;
import j23.e0;
import j23.i;
import j23.q;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import l23.s;
import oh5.l;

/* loaded from: classes8.dex */
public abstract class c extends s implements c0, q {

    /* renamed from: h */
    public static boolean f221843h;

    /* renamed from: f */
    public e0 f221844f;

    /* renamed from: g */
    public b43.q f221845g;

    @Override // l23.s
    public i E(String containerTag) {
        o.g(containerTag, "containerTag");
        return null;
    }

    public List F() {
        return ph5.c0.i(new gk0.a(), new gk0.c(), new e(), new d());
    }

    @Override // j23.q
    public void F3(String envId, String msg) {
        o.g(envId, "envId");
        o.g(msg, "msg");
        m2.j("MagicEmojiBaseBiz", "[ME] js exception: ".concat(msg), null);
    }

    public l G() {
        return new l(0, 0);
    }

    public abstract MEHolderView H();

    public abstract b I(String str, String str2, boolean z16);

    public abstract Map J(boolean z16);

    @Override // j23.c0
    public void J2(int i16, View view, int i17, int i18, int i19, int i26) {
        o.g(view, "view");
        m2.j("MagicEmojiBaseBiz", "[ME] canvas layout id = " + i16 + ", holder size = " + i17 + ' ' + i19 + ' ' + i26, null);
    }

    public void K() {
    }

    public abstract void L(MBBuildConfig mBBuildConfig);

    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ek0.c.M():boolean");
    }

    @Override // j23.c0
    public void j7(int i16, View view) {
        o.g(view, "view");
        m2.j("MagicEmojiBaseBiz", "[ME] canvas destroy id = " + i16, null);
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    @Override // j23.q
    public void onDestroy(int i16) {
        m2.j("MagicEmojiBaseBiz", "[ME] biz destroy with reason = " + i16, null);
    }

    @Override // j23.c0
    public void p(int i16, boolean z16) {
        m2.j("MagicEmojiBaseBiz", "[ME] first frame rendered", null);
    }

    @Override // j23.c0
    public void z6(int i16, View view) {
        int iIntValue;
        o.g(view, "view");
        MEHolderView mEHolderViewH = H();
        m2.j("MagicEmojiBaseBiz", "[ME] canvas created id = " + i16 + ", holder size = " + mEHolderViewH.getTop() + ' ' + mEHolderViewH.getWidth() + ' ' + mEHolderViewH.getHeight(), null);
        FrameLayout frameLayout = mEHolderViewH.f64650e;
        Integer numValueOf = frameLayout != null ? Integer.valueOf(mEHolderViewH.indexOfChild(frameLayout)) : null;
        FrameLayout frameLayout2 = mEHolderViewH.f64651f;
        Integer numValueOf2 = frameLayout2 != null ? Integer.valueOf(mEHolderViewH.indexOfChild(frameLayout2)) : null;
        if (numValueOf != null && numValueOf2 != null) {
            int iIntValue2 = numValueOf.intValue() - numValueOf2.intValue();
            iIntValue = numValueOf.intValue();
            if (iIntValue2 > 1) {
                iIntValue--;
            }
        } else if (numValueOf != null) {
            iIntValue = numValueOf.intValue() - 1;
            if (iIntValue < 0) {
                iIntValue = 0;
            }
        } else {
            iIntValue = numValueOf2 != null ? numValueOf2.intValue() + 1 : -1;
        }
        mEHolderViewH.addView(view, iIntValue, new ViewGroup.LayoutParams(-1, -1));
    }
}
