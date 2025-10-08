package b45;

import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f12108e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12109f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12110g;

    public g5(SendAppMessageWrapperUI sendAppMessageWrapperUI, String str, LinkedList linkedList, int i16) {
        this.f12110g = sendAppMessageWrapperUI;
        this.f12107d = str;
        this.f12108e = linkedList;
        this.f12109f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12110g;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = sendAppMessageWrapperUI.f197661n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        sendAppMessageWrapperUI.S6(this.f12107d, this.f12108e, this.f12109f);
    }
}
