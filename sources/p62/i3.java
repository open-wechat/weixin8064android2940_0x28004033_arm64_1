package p62;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f324826d;

    /* renamed from: e */
    public final /* synthetic */ int f324827e;

    /* renamed from: f */
    public final /* synthetic */ j3 f324828f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(int i16, j3 j3Var, Continuation continuation) {
        super(2, continuation);
        this.f324827e = i16;
        this.f324828f = j3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i3(this.f324827e, this.f324828f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objD;
        Object objD2;
        Object objD3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324826d;
        int i17 = this.f324827e;
        j3 j3Var = this.f324828f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (i17 == 1) {
                MMPAGView mMPAGView = j3Var.f324853m;
                if (mMPAGView != null) {
                    hd2.t tVar = hd2.t.f260675a;
                    hd2.h hVar = hd2.h.f260641u;
                    this.f324826d = 1;
                    objD3 = tVar.d(hVar, mMPAGView, this);
                    if (objD3 == aVar) {
                        return aVar;
                    }
                }
            } else if (j3Var.f324856p < 1) {
                MMPAGView mMPAGView2 = j3Var.f324853m;
                if (mMPAGView2 != null) {
                    hd2.t tVar2 = hd2.t.f260675a;
                    hd2.h hVar2 = hd2.h.f260643w;
                    this.f324826d = 2;
                    objD2 = tVar2.d(hVar2, mMPAGView2, this);
                    if (objD2 == aVar) {
                        return aVar;
                    }
                }
            } else {
                MMPAGView mMPAGView3 = j3Var.f324853m;
                if (mMPAGView3 != null) {
                    hd2.t tVar3 = hd2.t.f260675a;
                    hd2.h hVar3 = hd2.h.f260642v;
                    this.f324826d = 3;
                    objD = tVar3.d(hVar3, mMPAGView3, this);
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
        j3Var.f324856p = i17;
        MMPAGView mMPAGView4 = j3Var.f324853m;
        if (mMPAGView4 != null) {
            mMPAGView4.setRepeatCount(1);
        }
        MMPAGView mMPAGView5 = j3Var.f324853m;
        if (mMPAGView5 != null) {
            mMPAGView5.g();
        }
        MMPAGView mMPAGView6 = j3Var.f324853m;
        if (mMPAGView6 != null) {
            mMPAGView6.a(j3Var.f324854n);
        }
        View view = j3Var.f324850g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCommonLuckyMoneyBubbleViewCallback$updateLuckyMoneyCount$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveCommonLuckyMoneyBubbleViewCallback$updateLuckyMoneyCount$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = j3Var.f324852i;
        if (textView != null) {
            textView.setText("x" + i17);
        }
        TextView textView2 = j3Var.f324852i;
        if (textView2 != null) {
            textView2.setVisibility(i17 == 1 ? 8 : 0);
        }
        return oh5.f0.f319900a;
    }
}
