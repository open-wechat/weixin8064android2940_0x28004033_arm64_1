package ua5;

import android.graphics.Matrix;
import cb5.j;
import cb5.q;
import com.tencent.mm.zoomimage.ZoomImageView;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.k;
import oh5.f0;
import wa5.g;
import wa5.v;

/* loaded from: classes14.dex */
public final class a implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ZoomImageView f371691d;

    public a(ZoomImageView zoomImageView) {
        this.f371691d = zoomImageView;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        v vVar = (v) obj;
        ZoomImageView zoomImageView = this.f371691d;
        long j16 = ((g) ((g3) zoomImageView.getZoomable().f14121o).getValue()).f390240a;
        Matrix matrix = zoomImageView.f201523n;
        ab5.c.a(matrix, vVar, j16, false, 4, null);
        super/*android.widget.ImageView*/.setImageMatrix(matrix);
        q qVar = zoomImageView.f201525p;
        if (qVar != null) {
            qVar.f21982f.setAlpha(qVar.f21980d);
            j jVar = qVar.f21984h;
            jVar.a();
            if (!jVar.f21943j) {
                jVar.f21943j = true;
                long j17 = 800;
                jVar.f21942i = System.currentTimeMillis() + j17;
                jVar.f21934a.postDelayed(jVar.f21941h, j17);
            }
        }
        return f0.f319900a;
    }
}
