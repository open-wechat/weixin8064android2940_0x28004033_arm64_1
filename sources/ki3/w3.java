package ki3;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.ui.CameraFrontSightView;
import com.tencent.mm.plugin.mmsight.ui.MMSightCaptureTouchView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class w3 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final View f290305d;

    /* renamed from: e, reason: collision with root package name */
    public final CameraFrontSightView f290306e;

    /* renamed from: f, reason: collision with root package name */
    public final MMSightCaptureTouchView f290307f;

    /* renamed from: g, reason: collision with root package name */
    public long f290308g;

    public w3(View view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290305d = view;
        View viewFindViewById = view.findViewById(R.id.b6q);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        CameraFrontSightView cameraFrontSightView = (CameraFrontSightView) viewFindViewById;
        this.f290306e = cameraFrontSightView;
        View viewFindViewById2 = view.findViewById(R.id.b6u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        MMSightCaptureTouchView mMSightCaptureTouchView = (MMSightCaptureTouchView) viewFindViewById2;
        this.f290307f = mMSightCaptureTouchView;
        boolean z16 = x8.f182599a;
        this.f290308g = SystemClock.elapsedRealtime();
        int iB = is4.a.b(view.getContext(), 120);
        cameraFrontSightView.b(iB, iB);
        mMSightCaptureTouchView.setTouchCallback(new v3(this, status));
    }
}
