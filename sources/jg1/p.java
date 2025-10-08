package jg1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.v1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.wechat.aff.affroam.q0;
import com.tencent.wechat.aff.affroam.u;
import jh1.c1;
import jh1.f0;
import jh1.i0;
import jh1.j0;

/* loaded from: classes7.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f279811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f279812e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f279813f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i0 f279814g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, j0 j0Var, q0 q0Var, i0 i0Var) {
        super(0);
        this.f279811d = qVar;
        this.f279812e = j0Var;
        this.f279813f = q0Var;
        this.f279814g = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        j0 j0Var = this.f279812e;
        long jA = j0Var.a();
        q qVar = this.f279811d;
        qVar.f279818p = jA;
        StringBuilder sb6 = new StringBuilder("[onRefreshWholeUi] pkgId=");
        sb6.append(j0Var.a());
        sb6.append(", state=");
        q0 q0Var = this.f279813f;
        sb6.append(q0Var);
        sb6.append(", error=");
        i0 i0Var = this.f279814g;
        sb6.append(i0Var);
        m2.j(qVar.f279815m, sb6.toString(), null);
        if (q0Var != q0.AFFROAM_TASK_STATE_INITED && q0Var != q0.AFFROAM_TASK_STATE_QUIT && q0Var != q0.AFFROAM_TASK_STATE_DELETING && q0Var != q0.AFFROAM_TASK_STATE_PAUSED) {
            qVar.g();
            qVar.l(0);
            WeImageView weImageView = qVar.f279817o;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("iconIv");
                throw null;
            }
            weImageView.s(R.raw.icons_outlined_backup, R.color.BW_50);
        }
        switch (q0Var) {
            case AFFROAM_TASK_STATE_INITED:
            case AFFROAM_TASK_STATE_PAUSED:
            case AFFROAM_TASK_STATE_QUIT:
            case AFFROAM_TASK_STATE_DELETING:
                qVar.e();
                break;
            case AFFROAM_TASK_STATE_PREPARING:
                TextView textView = qVar.f279816n;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("titleTv");
                    throw null;
                }
                textView.setText(R.string.n0h);
                break;
            case AFFROAM_TASK_STATE_RUNNING:
                qVar.E2((f0) j0Var, -1.0f);
                break;
            case AFFROAM_TASK_STATE_COMPLETED:
                if (j0Var instanceof c1) {
                    TextView textView2 = qVar.f279816n;
                    if (textView2 == null) {
                        kotlin.jvm.internal.o.o("titleTv");
                        throw null;
                    }
                    textView2.setText(R.string.aas);
                    break;
                } else {
                    TextView textView3 = qVar.f279816n;
                    if (textView3 == null) {
                        kotlin.jvm.internal.o.o("titleTv");
                        throw null;
                    }
                    textView3.setText(R.string.a_w);
                    break;
                }
            case AFFROAM_TASK_STATE_STOPPED:
                String str = j0Var instanceof c1 ? v1.f87495b : v1.f87494a;
                TextView textView4 = qVar.f279816n;
                if (textView4 == null) {
                    kotlin.jvm.internal.o.o("titleTv");
                    throw null;
                }
                textView4.setText(a3.k(R.string.n0l, str));
                break;
            case AFFROAM_TASK_STATE_ERROR:
                switch (i0Var.ordinal()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        String str2 = j0Var instanceof c1 ? v1.f87495b : v1.f87494a;
                        TextView textView5 = qVar.f279816n;
                        if (textView5 == null) {
                            kotlin.jvm.internal.o.o("titleTv");
                            throw null;
                        }
                        textView5.setText(a3.k(R.string.n08, str2));
                        break;
                    case 4:
                        if (j0Var instanceof c1) {
                            TextView textView6 = qVar.f279816n;
                            if (textView6 == null) {
                                kotlin.jvm.internal.o.o("titleTv");
                                throw null;
                            }
                            textView6.setText(R.string.n06);
                            break;
                        } else {
                            ih1.c cVar = ih1.d.f270020i;
                            u uVar = ((f0) j0Var).f279942a.f202443g;
                            kotlin.jvm.internal.o.f(uVar, "getTargetDevice(...)");
                            ih1.d dVarA = cVar.a(uVar);
                            TextView textView7 = qVar.f279816n;
                            if (textView7 == null) {
                                kotlin.jvm.internal.o.o("titleTv");
                                throw null;
                            }
                            textView7.setText(textView7.getContext().getString(R.string.f48671n04, dVarA.b()));
                            break;
                        }
                    case 5:
                    case 7:
                        TextView textView8 = qVar.f279816n;
                        if (textView8 == null) {
                            kotlin.jvm.internal.o.o("titleTv");
                            throw null;
                        }
                        textView8.setText(R.string.f48670n03);
                        break;
                    case 8:
                        TextView textView9 = qVar.f279816n;
                        if (textView9 == null) {
                            kotlin.jvm.internal.o.o("titleTv");
                            throw null;
                        }
                        textView9.setText(R.string.mzl);
                        break;
                }
            case AFFROAM_TASK_STATE_IMPORTING:
                TextView textView10 = qVar.f279816n;
                if (textView10 == null) {
                    kotlin.jvm.internal.o.o("titleTv");
                    throw null;
                }
                textView10.setText(R.string.n0b);
                break;
            case AFFROAM_TASK_STATE_CONNECTING:
                TextView textView11 = qVar.f279816n;
                if (textView11 == null) {
                    kotlin.jvm.internal.o.o("titleTv");
                    throw null;
                }
                textView11.setText(R.string.mzx);
                break;
        }
        return oh5.f0.f319900a;
    }
}
