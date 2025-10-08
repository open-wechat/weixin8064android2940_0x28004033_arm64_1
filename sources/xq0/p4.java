package xq0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.media.camera.view.control.CameraFocusView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f426622e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(ShootComposingPluginLayout shootComposingPluginLayout, Context context) {
        super(0);
        this.f426621d = shootComposingPluginLayout;
        this.f426622e = context;
    }

    @Override // di5.a
    public Object invoke() {
        CameraFocusView cameraFocusView = (CameraFocusView) this.f426621d.findViewById(R.id.res);
        int iB = is4.a.b(this.f426622e, 120);
        cameraFocusView.c(iB, iB);
        return cameraFocusView;
    }
}
