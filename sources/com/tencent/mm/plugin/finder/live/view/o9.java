package com.tencent.mm.plugin.finder.live.view;

import android.widget.Toast;
import com.tencent.mm.R;
import wq4.fu1;

/* loaded from: classes3.dex */
public final class o9 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q2 f110189d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f110190e;

    /* renamed from: f */
    public final /* synthetic */ di5.p f110191f;

    /* renamed from: g */
    public final /* synthetic */ long f110192g;

    /* renamed from: h */
    public final /* synthetic */ FinderLiveProductRecordView f110193h;

    /* renamed from: i */
    public final /* synthetic */ int f110194i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(kotlinx.coroutines.q2 q2Var, kotlin.jvm.internal.h0 h0Var, di5.p pVar, long j16, FinderLiveProductRecordView finderLiveProductRecordView, int i16) {
        super(3);
        this.f110189d = q2Var;
        this.f110190e = h0Var;
        this.f110191f = pVar;
        this.f110192g = j16;
        this.f110193h = finderLiveProductRecordView;
        this.f110194i = i16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errMsg = (String) obj2;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g((fu1) obj3, "<anonymous parameter 2>");
        kotlinx.coroutines.o2.a(this.f110189d, null, 1, null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f110190e.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f110191f.invoke(Boolean.valueOf(zBooleanValue), Long.valueOf(this.f110192g));
        if (!zBooleanValue) {
            if (!(errMsg.length() > 0)) {
                errMsg = null;
            }
            FinderLiveProductRecordView finderLiveProductRecordView = this.f110193h;
            if (errMsg == null) {
                int i16 = this.f110194i;
                switch (i16) {
                    case 105:
                        FinderLiveProductRecordView.e(finderLiveProductRecordView, R.string.e6t);
                        break;
                    case 106:
                        FinderLiveProductRecordView.e(finderLiveProductRecordView, R.string.e6u);
                        break;
                    case 107:
                        FinderLiveProductRecordView.e(finderLiveProductRecordView, R.string.e6r);
                        break;
                    default:
                        tw4.u7.makeText(finderLiveProductRecordView.getContext(), "cmdId:" + i16 + " failed", 0);
                        break;
                }
            } else {
                int i17 = FinderLiveProductRecordView.f109700s;
                Toast toastMakeText = tw4.u7.makeText(finderLiveProductRecordView.getContext(), errMsg, 0);
                toastMakeText.setGravity(17, 0, 0);
                toastMakeText.show();
            }
        }
        return oh5.f0.f319900a;
    }
}
