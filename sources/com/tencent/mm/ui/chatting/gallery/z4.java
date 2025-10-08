package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.Pair;
import android.view.View;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class z4 extends mw4.a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189561b;

    public z4(ImageGalleryUI imageGalleryUI) {
        this.f189561b = imageGalleryUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mw4.a, android.app.SharedElementCallback
    public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
        if (view instanceof ow4.a) {
            ((ow4.a) view).q();
        }
        return super.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    @Override // mw4.a, android.app.SharedElementCallback
    public void onMapSharedElements(List list, Map map) {
        List<Pair> listA;
        if (list != null && map != null) {
            ImageGalleryUI imageGalleryUI = this.f189561b;
            View selectedView = imageGalleryUI.f188665o.getSelectedView();
            mw4.d dVar = mw4.d.f307406a;
            map.clear();
            if (selectedView != null && (listA = mw4.e.a(selectedView)) != null) {
                for (Pair pair : listA) {
                    if (list.contains(pair.second)) {
                        Object second = pair.second;
                        kotlin.jvm.internal.o.f(second, "second");
                        Object first = pair.first;
                        kotlin.jvm.internal.o.f(first, "first");
                        map.put(second, first);
                    }
                }
            }
        }
        super.onMapSharedElements(list, map);
    }
}
