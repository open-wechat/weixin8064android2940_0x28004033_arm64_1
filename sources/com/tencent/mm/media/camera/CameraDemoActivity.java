package com.tencent.mm.media.camera;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.media.camera.view.CameraKitView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import q5.b;
import s63.d;
import ul0.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/media/camera/CameraDemoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "plugin-camera_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class CameraDemoActivity extends AppCompatActivity {

    /* renamed from: e, reason: collision with root package name */
    public a f64847e;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().addFlags(2097280);
        getWindow().setFlags(201327616, 201327616);
        d.f352260a = true;
        getWindow().setFormat(-3);
        View viewInflate = getLayoutInflater().inflate(R.layout.f44036c3, (ViewGroup) null, false);
        CameraKitView cameraKitView = (CameraKitView) b.a(viewInflate, R.id.b5a);
        if (cameraKitView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.b5a)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        this.f64847e = new a(constraintLayout, cameraKitView);
        setContentView(constraintLayout);
        a aVar = this.f64847e;
        if (aVar != null) {
            aVar.f373976b.m0(this);
        } else {
            o.o("activityMainBinding");
            throw null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
