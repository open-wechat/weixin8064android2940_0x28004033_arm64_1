package j52;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.HashMap;
import wq4.kf1;
import wq4.q02;

/* loaded from: classes.dex */
public final class d5 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public MMSwitchBtn f276961d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f276962e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f276963f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f276964g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f276965h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f276966i;

    /* renamed from: m, reason: collision with root package name */
    public q02 f276967m;

    /* renamed from: n, reason: collision with root package name */
    public final b5 f276968n;

    /* renamed from: o, reason: collision with root package name */
    public final wc2.g f276969o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f276965h = new HashMap();
        b5 b5Var = new b5(this);
        this.f276968n = b5Var;
        this.f276969o = new wc2.g(getContext(), b5Var, new s4(this), null);
    }

    public static final void B3(d5 d5Var, boolean z16) {
        kf1 kf1Var;
        q02 q02Var = d5Var.f276967m;
        if (q02Var != null && (kf1Var = (kf1) q02Var.getCustom(2)) != null) {
            kf1Var.set(0, Integer.valueOf(z16 ? 1 : 0));
            ViewGroup viewGroup = d5Var.f276962e;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("tipsMoneyLayout");
                throw null;
            }
            viewGroup.setVisibility(z16 ? 0 : 8);
            TextView textView = d5Var.f276964g;
            if (textView == null) {
                kotlin.jvm.internal.o.o("quotaTextView");
                throw null;
            }
            textView.setText(d5Var.getContext().getResources().getString(R.string.ebm, Long.valueOf(kf1Var.getLong(1))));
            d5Var.C3(kf1Var, true);
        }
        String string = d5Var.getContext().getString(R.string.ebk);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (z16) {
            MMSwitchBtn mMSwitchBtn = d5Var.f276961d;
            if (mMSwitchBtn != null) {
                mMSwitchBtn.setContentDescription(d5Var.getContext().getString(R.string.efy, string));
                return;
            } else {
                kotlin.jvm.internal.o.o("switchBtn");
                throw null;
            }
        }
        MMSwitchBtn mMSwitchBtn2 = d5Var.f276961d;
        if (mMSwitchBtn2 != null) {
            mMSwitchBtn2.setContentDescription(d5Var.getContext().getString(R.string.efx, string));
        } else {
            kotlin.jvm.internal.o.o("switchBtn");
            throw null;
        }
    }

    public final void C3(kf1 kf1Var, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveRemindRestric", "updateQuotaMoneySetting amount " + kf1Var.getLong(1) + " enable: " + kf1Var.getInteger(0), null);
        kotlinx.coroutines.l.d(us4.m.b(getActivity()), null, null, new c5(this, kf1Var, z16, null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        r10 = r0.getValue();
     */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r10, int r11, android.content.Intent r12) {
        /*
            r9 = this;
            super.onActivityResult(r10, r11, r12)
            boolean r0 = r9.f276966i
            r1 = 0
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L56
            java.util.HashMap r11 = r9.f276965h
            monitor-enter(r11)
            java.util.Set r12 = r11.entrySet()     // Catch: java.lang.Throwable -> L53
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> L53
        L15:
            boolean r0 = r12.hasNext()     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L38
            java.lang.Object r0 = r12.next()     // Catch: java.lang.Throwable -> L53
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L53
            java.lang.Object r4 = r0.getKey()     // Catch: java.lang.Throwable -> L53
            java.lang.Number r4 = (java.lang.Number) r4     // Catch: java.lang.Throwable -> L53
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L53
            if (r4 != r10) goto L2f
            r4 = r3
            goto L30
        L2f:
            r4 = r1
        L30:
            if (r4 == 0) goto L15
            java.lang.Object r10 = r0.getValue()     // Catch: java.lang.Throwable -> L53
            monitor-exit(r11)
            goto L3a
        L38:
            monitor-exit(r11)
            r10 = r2
        L3a:
            uc2.a r10 = (uc2.a) r10
            if (r10 == 0) goto La2
            androidx.appcompat.app.AppCompatActivity r11 = r9.getActivity()
            kotlinx.coroutines.x0 r3 = us4.m.b(r11)
            r4 = 0
            r5 = 0
            j52.v4 r6 = new j52.v4
            r6.<init>(r9, r10, r2)
            r7 = 3
            r8 = 0
            kotlinx.coroutines.l.d(r3, r4, r5, r6, r7, r8)
            goto La2
        L53:
            r10 = move-exception
            monitor-exit(r11)
            throw r10
        L56:
            if (r11 != r3) goto La2
            if (r12 == 0) goto La2
            java.lang.String r10 = "KEY_SELECT_MOUNT"
            r4 = 0
            long r10 = r12.getLongExtra(r10, r4)
            int r12 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r12 <= 0) goto La2
            wq4.q02 r12 = r9.f276967m
            if (r12 == 0) goto La2
            r0 = 2
            com.tencent.mm.protobuf.f r12 = r12.getCustom(r0)
            wq4.kf1 r12 = (wq4.kf1) r12
            if (r12 == 0) goto La2
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            r12.set(r3, r0)
            android.widget.TextView r0 = r9.f276964g
            if (r0 == 0) goto L9c
            android.app.Activity r2 = r9.getContext()
            android.content.res.Resources r2 = r2.getResources()
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            r11 = 2131765991(0x7f102ae7, float:1.916316E38)
            java.lang.String r10 = r2.getString(r11, r10)
            r0.setText(r10)
            r9.C3(r12, r1)
            goto La2
        L9c:
            java.lang.String r10 = "quotaTextView"
            kotlin.jvm.internal.o.o(r10)
            throw r2
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.d5.onActivityResult(int, int, android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0105  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewCreated(android.view.View r10) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.d5.onViewCreated(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f276965h = new HashMap();
        b5 b5Var = new b5(this);
        this.f276968n = b5Var;
        this.f276969o = new wc2.g(getContext(), b5Var, new s4(this), null);
    }
}
