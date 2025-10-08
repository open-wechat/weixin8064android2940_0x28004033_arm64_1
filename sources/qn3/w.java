package qn3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.box.ScanOCRDialogBackgroundOpView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final r f338283a;

    /* renamed from: b, reason: collision with root package name */
    public ym3.a f338284b;

    /* renamed from: c, reason: collision with root package name */
    public m f338285c;

    /* renamed from: d, reason: collision with root package name */
    public q f338286d;

    /* renamed from: e, reason: collision with root package name */
    public int f338287e;

    /* renamed from: f, reason: collision with root package name */
    public float f338288f;

    /* renamed from: g, reason: collision with root package name */
    public int f338289g;

    /* renamed from: h, reason: collision with root package name */
    public float f338290h;

    /* renamed from: i, reason: collision with root package name */
    public float f338291i;

    /* renamed from: j, reason: collision with root package name */
    public final s f338292j;

    public w(r ocrViewModel) {
        kotlin.jvm.internal.o.g(ocrViewModel, "ocrViewModel");
        this.f338283a = ocrViewModel;
        this.f338290h = 0.01f;
        this.f338291i = 0.01f;
        this.f338292j = new s();
    }

    public final boolean a() {
        p pVar = ((l) this.f338283a).f338245k;
        return (pVar != null ? pVar.f338274w : false) || this.f338292j.f338278a;
    }

    public final void b(int i16) {
        m2.j("MicroMsg.ImageOCRZoomHelper", "onZoomStateChanged currentZoomState: %s, target: %s", Integer.valueOf(this.f338287e), Integer.valueOf(i16));
        if (this.f338287e != i16) {
            this.f338287e = i16;
            an3.q qVar = ((l) this.f338283a).f338249o;
            if (qVar != null) {
                ScanOCRDialogBackgroundOpView scanOCRDialogBackgroundOpView = (ScanOCRDialogBackgroundOpView) qVar;
                if (i16 == 1) {
                    ImageView imageView = scanOCRDialogBackgroundOpView.f149380e;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.c77);
                    }
                    ImageView imageView2 = scanOCRDialogBackgroundOpView.f149380e;
                    if (imageView2 == null) {
                        return;
                    }
                    imageView2.setContentDescription(scanOCRDialogBackgroundOpView.getResources().getString(R.string.i_9));
                    return;
                }
                ImageView imageView3 = scanOCRDialogBackgroundOpView.f149380e;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.c78);
                }
                ImageView imageView4 = scanOCRDialogBackgroundOpView.f149380e;
                if (imageView4 == null) {
                    return;
                }
                imageView4.setContentDescription(scanOCRDialogBackgroundOpView.getResources().getString(R.string.i__));
            }
        }
    }

    public final void c(float f16, float f17) {
        d();
        ym3.a aVar = this.f338284b;
        if (aVar == null) {
            return;
        }
        float fE = aVar.e();
        float fC = aVar.c();
        Float fValueOf = Float.valueOf(fE);
        q qVar = this.f338286d;
        kotlin.jvm.internal.o.d(qVar);
        Boolean boolValueOf = Boolean.valueOf(qVar.f338275a);
        q qVar2 = this.f338286d;
        kotlin.jvm.internal.o.d(qVar2);
        Float fValueOf2 = Float.valueOf(qVar2.f338276b);
        q qVar3 = this.f338286d;
        kotlin.jvm.internal.o.d(qVar3);
        m2.j("MicroMsg.ImageOCRZoomHelper", "processZoom currentScale: %s, isLongImage: %s, showDoubleScale: %s, showDefaultScale: %s, scaleRate: %s, centerX: %s, centerY: %s, zoomState: %s", fValueOf, boolValueOf, fValueOf2, Float.valueOf(qVar3.f338277c), Float.valueOf(fC), Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(this.f338287e));
        q qVar4 = this.f338286d;
        kotlin.jvm.internal.o.d(qVar4);
        boolean z16 = qVar4.f338275a;
        s sVar = this.f338292j;
        if (!z16) {
            int i16 = this.f338287e;
            if (i16 == 1) {
                float fB = aVar.b(f16, f17);
                sVar.getClass();
                sVar.f338279b = fB;
                sVar.f338278a = true;
                m mVar = this.f338285c;
                if (mVar != null) {
                    ((n) mVar).a(2);
                }
                b(2);
                return;
            }
            if (i16 == 2) {
                sVar.getClass();
                q qVar5 = this.f338286d;
                kotlin.jvm.internal.o.d(qVar5);
                sVar.f338279b = qVar5.f338277c;
                sVar.f338278a = true;
                m mVar2 = this.f338285c;
                if (mVar2 != null) {
                    ((n) mVar2).b(2);
                }
                b(1);
                q qVar6 = this.f338286d;
                kotlin.jvm.internal.o.d(qVar6);
                aVar.a(qVar6.f338277c, f16, f17);
                return;
            }
            return;
        }
        int i17 = this.f338287e;
        if (i17 == 1) {
            sVar.getClass();
            q qVar7 = this.f338286d;
            kotlin.jvm.internal.o.d(qVar7);
            sVar.f338279b = qVar7.f338276b;
            sVar.f338278a = true;
            m mVar3 = this.f338285c;
            if (mVar3 != null) {
                ((n) mVar3).a(2);
            }
            q qVar8 = this.f338286d;
            kotlin.jvm.internal.o.d(qVar8);
            aVar.a(qVar8.f338276b, f16, f17);
            b(2);
            return;
        }
        if (i17 == 2) {
            sVar.getClass();
            q qVar9 = this.f338286d;
            kotlin.jvm.internal.o.d(qVar9);
            sVar.f338279b = qVar9.f338277c;
            sVar.f338278a = true;
            m mVar4 = this.f338285c;
            if (mVar4 != null) {
                ((n) mVar4).b(2);
            }
            q qVar10 = this.f338286d;
            kotlin.jvm.internal.o.d(qVar10);
            aVar.a(qVar10.f338277c, f16, f17);
            b(1);
        }
    }

    public final void d() {
        if (this.f338286d == null) {
            p pVar = ((l) this.f338283a).f338245k;
            this.f338286d = pVar != null ? pVar.f338269r : new q();
        }
        if (this.f338284b instanceof z) {
            return;
        }
        q qVar = this.f338286d;
        if (qVar != null) {
            qVar.f338277c = 1.0f;
        }
        if (qVar == null) {
            return;
        }
        qVar.f338276b = 2.0f;
    }
}
