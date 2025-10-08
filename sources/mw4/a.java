package mw4;

import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Parcelable;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public class a extends SharedElementCallback {

    /* renamed from: a, reason: collision with root package name */
    public String f307399a = "";

    public void a(List list, Map map) {
    }

    @Override // android.app.SharedElementCallback
    public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
        Parcelable parcelableOnCaptureSharedElementSnapshot;
        try {
            parcelableOnCaptureSharedElementSnapshot = super.onCaptureSharedElementSnapshot(view, matrix, rectF);
        } catch (Throwable th6) {
            m2.n(this.f307399a, th6, "onCaptureSharedElementSnapshot err", new Object[0]);
            parcelableOnCaptureSharedElementSnapshot = super.onCaptureSharedElementSnapshot(null, matrix, rectF);
        }
        Objects.toString(view);
        Objects.toString(matrix);
        Objects.toString(rectF);
        Objects.toString(parcelableOnCaptureSharedElementSnapshot);
        o.d(parcelableOnCaptureSharedElementSnapshot);
        return parcelableOnCaptureSharedElementSnapshot;
    }

    @Override // android.app.SharedElementCallback
    public View onCreateSnapshotView(Context context, Parcelable parcelable) {
        View viewOnCreateSnapshotView = super.onCreateSnapshotView(context, parcelable);
        Objects.toString(context);
        Objects.toString(parcelable);
        Objects.toString(viewOnCreateSnapshotView);
        return viewOnCreateSnapshotView;
    }

    @Override // android.app.SharedElementCallback
    public void onMapSharedElements(List list, Map map) {
        Objects.toString(list);
        Objects.toString(map);
        super.onMapSharedElements(list, map);
    }

    @Override // android.app.SharedElementCallback
    public void onRejectSharedElements(List list) {
        Objects.toString(list);
        super.onRejectSharedElements(list);
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementEnd(List list, List list2, List list3) {
        Objects.toString(list);
        Objects.toString(list2);
        Objects.toString(list3);
        super.onSharedElementEnd(list, list2, list3);
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementStart(List list, List list2, List list3) {
        Objects.toString(list);
        Objects.toString(list2);
        Objects.toString(list3);
        super.onSharedElementStart(list, list2, list3);
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementsArrived(List list, List list2, SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
        Objects.toString(list);
        Objects.toString(list2);
        Objects.toString(onSharedElementsReadyListener);
        super.onSharedElementsArrived(list, list2, onSharedElementsReadyListener);
    }
}
