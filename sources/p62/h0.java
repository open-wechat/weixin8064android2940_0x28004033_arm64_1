package p62;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f324797d;

    /* renamed from: e */
    public final /* synthetic */ i0 f324798e;

    /* renamed from: f */
    public final /* synthetic */ int f324799f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f324798e = i0Var;
        this.f324799f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f324798e, this.f324799f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objD;
        Object objD2;
        Object objD3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324797d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        int i17 = this.f324799f;
        i0 i0Var = this.f324798e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!i0Var.f324821q) {
                com.tencent.mm.sdk.platformtools.m2.j(i0Var.f324817m, "has released, return", null);
                return f0Var;
            }
            if (i17 == 1) {
                MMPAGView mMPAGViewZ = i0Var.z();
                if (mMPAGViewZ != null) {
                    hd2.t tVar = hd2.t.f260675a;
                    hd2.h hVar = hd2.h.f260641u;
                    this.f324797d = 1;
                    objD3 = tVar.d(hVar, mMPAGViewZ, this);
                    if (objD3 == aVar) {
                        return aVar;
                    }
                }
            } else if (i0Var.f324820p < 1) {
                MMPAGView mMPAGViewZ2 = i0Var.z();
                if (mMPAGViewZ2 != null) {
                    hd2.t tVar2 = hd2.t.f260675a;
                    hd2.h hVar2 = hd2.h.f260643w;
                    this.f324797d = 2;
                    objD2 = tVar2.d(hVar2, mMPAGViewZ2, this);
                    if (objD2 == aVar) {
                        return aVar;
                    }
                }
            } else {
                MMPAGView mMPAGViewZ3 = i0Var.z();
                if (mMPAGViewZ3 != null) {
                    hd2.t tVar3 = hd2.t.f260675a;
                    hd2.h hVar3 = hd2.h.f260642v;
                    this.f324797d = 3;
                    objD = tVar3.d(hVar3, mMPAGViewZ3, this);
                    if (objD == aVar) {
                        return aVar;
                    }
                }
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            objD3 = obj;
        } else if (i16 == 2) {
            ResultKt.throwOnFailure(obj);
            objD2 = obj;
        } else {
            if (i16 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objD = obj;
        }
        i0Var.f324820p = i17;
        MMPAGView mMPAGViewZ4 = i0Var.z();
        if (mMPAGViewZ4 != null) {
            mMPAGViewZ4.setProgress(0.0d);
        }
        MMPAGView mMPAGViewZ5 = i0Var.z();
        if (mMPAGViewZ5 != null) {
            mMPAGViewZ5.setRepeatCount(1);
        }
        MMPAGView mMPAGViewZ6 = i0Var.z();
        if (mMPAGViewZ6 != null) {
            mMPAGViewZ6.g();
        }
        MMPAGView mMPAGViewZ7 = i0Var.z();
        if (mMPAGViewZ7 != null) {
            mMPAGViewZ7.a(i0Var.f324818n);
        }
        if (i0Var.q().getVisibility() == 8) {
            View viewQ = i0Var.q();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewQ, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAnchorLuckyMoneyBubbleViewCallback$updateLuckyMoneyCount$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewQ.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewQ, "com/tencent/mm/plugin/finder/live/component/FinderLiveAnchorLuckyMoneyBubbleViewCallback$updateLuckyMoneyCount$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i0Var.v();
        }
        if (i0Var.t()) {
            TextView textViewY = i0Var.y();
            if (textViewY != null) {
                textViewY.setVisibility(0);
            }
            MMActivity mMActivity = i0Var.f324815h;
            if (i17 <= 1) {
                TextView textViewY2 = i0Var.y();
                if (textViewY2 != null) {
                    textViewY2.setText(mMActivity.getResources().getString(R.string.dsp));
                }
            } else {
                if (2 <= i17 && i17 < 10) {
                    TextView textViewY3 = i0Var.y();
                    if (textViewY3 != null) {
                        textViewY3.setText(mMActivity.getResources().getString(R.string.dso, Integer.valueOf(i17)));
                    }
                } else {
                    TextView textViewY4 = i0Var.y();
                    if (textViewY4 != null) {
                        textViewY4.setText("x" + i17);
                    }
                }
            }
        } else {
            TextView textViewY5 = i0Var.y();
            if (textViewY5 != null) {
                textViewY5.setText("x" + i17);
            }
            TextView textViewY6 = i0Var.y();
            if (textViewY6 != null) {
                textViewY6.setVisibility(i17 == 1 ? 8 : 0);
            }
        }
        return f0Var;
    }
}
