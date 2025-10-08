package m83;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.recyclerview.ScreenThumbLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.o1;
import com.tencent.xweb.p1;
import com.tencent.xweb.r1;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import s65.u2;

/* loaded from: classes13.dex */
public final class n implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f303486a;

    public n(p pVar) {
        this.f303486a = pVar;
    }

    @Override // com.tencent.xweb.o1
    public void a() {
        m2.j("MicroMsg.ScreenFileProjector", "xfile on user cancel finish", null);
        e3.sa().h();
    }

    @Override // com.tencent.xweb.o1
    public void b(String str, HashMap map) {
    }

    @Override // com.tencent.xweb.o1
    public void c() {
    }

    @Override // com.tencent.xweb.o1
    public void d(int i16, Bitmap thumbnail) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(thumbnail, "thumbnail");
        m2.j("MicroMsg.ScreenFileProjector", "xfile onThumbnailLoad " + i16, null);
        b1 thumbUiLayout = this.f303486a.getThumbUiLayout();
        if (thumbUiLayout != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = thumbUiLayout.f303379c;
            if (copyOnWriteArrayList.size() <= i16) {
                copyOnWriteArrayList.add(thumbnail);
            } else {
                copyOnWriteArrayList.set(i16, thumbnail);
            }
            p83.b bVar = thumbUiLayout.f303383g;
            if (bVar != null) {
                bVar.f325784g = thumbnail.getWidth();
                bVar.f325785h = thumbnail.getHeight();
            }
            p83.e eVar = thumbUiLayout.f303382f;
            if (eVar != null) {
                p83.b bVar2 = thumbUiLayout.f303383g;
                int i17 = bVar2 != null ? (int) bVar2.f325787m : 0;
                FrameLayout frameLayout = thumbUiLayout.f303385i;
                if (frameLayout != null) {
                    frameLayout.getMeasuredWidth();
                }
                eVar.f325795e = i17;
            }
            ScreenThumbLayoutManager screenThumbLayoutManager = thumbUiLayout.f303381e;
            if (screenThumbLayoutManager != null) {
                p83.b bVar3 = thumbUiLayout.f303383g;
                int i18 = bVar3 != null ? (int) bVar3.f325787m : 0;
                FrameLayout frameLayout2 = thumbUiLayout.f303385i;
                screenThumbLayoutManager.f141585w = frameLayout2 != null ? frameLayout2.getMeasuredWidth() : 0;
                screenThumbLayoutManager.f141584v = i18;
            }
            if (i16 == (thumbUiLayout.f303394r + 1) * 10 || i16 == thumbUiLayout.f303390n - 1) {
                thumbUiLayout.f303392p = false;
                p83.b bVar4 = thumbUiLayout.f303383g;
                if (bVar4 != null) {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        Bitmap bitmap = (Bitmap) it.next();
                        if (bitmap != null) {
                            copyOnWriteArrayList2.add(bitmap);
                        }
                    }
                    bVar4.f325783f = copyOnWriteArrayList2;
                    bVar4.notifyDataSetChanged();
                }
                if (thumbUiLayout.f303394r == thumbUiLayout.f303395s - 1) {
                    thumbUiLayout.f303393q = true;
                    return;
                }
                p83.b bVar5 = thumbUiLayout.f303383g;
                if (bVar5 != null) {
                    Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.k((int) bVar5.f325787m, (int) bVar5.f325788n, Bitmap.Config.ARGB_8888, false);
                    kotlin.jvm.internal.o.f(bitmapK, "createBitmap(...)");
                    bVar5.f325783f.add(bitmapK);
                    bVar5.notifyItemInserted(bVar5.f325783f.size() - 1);
                }
            }
        }
    }

    @Override // com.tencent.xweb.o1
    public void e(int i16) {
        m2.j("MicroMsg.ScreenFileProjector", "xfile onPageCountUpdate " + i16, null);
        p pVar = this.f303486a;
        pVar.setMMaxCount(i16);
        k1 mScreenReportData = pVar.getMScreenReportData();
        if (mScreenReportData != null) {
            mScreenReportData.f303460a = pVar.K;
        }
        b1 thumbUiLayout = pVar.getThumbUiLayout();
        if (thumbUiLayout != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(pVar.Q + 1);
            sb6.append('/');
            sb6.append(i16);
            String str = sb6.toString();
            kotlin.jvm.internal.o.g(str, "str");
            FrameLayout frameLayout = thumbUiLayout.f303387k;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            thumbUiLayout.f303391o = str;
            y0 y0Var = thumbUiLayout.f303386j;
            if (y0Var != null) {
                y0Var.e(str);
            }
        }
    }

    @Override // com.tencent.xweb.o1
    public void f(int i16, int i17, int i18) {
        m2.j("MicroMsg.ScreenFileProjector", "xfile onPageChange " + i16 + " and pageWidth " + i17 + " and pageHeight " + i18, null);
        p pVar = this.f303486a;
        int i19 = pVar.Q;
        if (i16 > i19 && i19 != -1) {
            pVar.j();
            m2.j("MicroMsg.ScreenProjectReportHelper", "markScrollFlipPage", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 12L, 1L);
            b.c(pVar, a.f303356p, null, 2, null);
        } else if (i16 < i19 && i19 != -1) {
            pVar.j();
            m2.j("MicroMsg.ScreenProjectReportHelper", "markScrollFlipPage", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 12L, 1L);
            b.c(pVar, a.f303357q, null, 2, null);
        }
        if (!pVar.L) {
            pVar.L = true;
            b1 thumbUiLayout = pVar.getThumbUiLayout();
            if (thumbUiLayout != null) {
                thumbUiLayout.b();
            }
        }
        pVar.setMCurrentIndex(i16);
        pVar.setMCurrentScale(1.0f);
        pVar.setMCurrentPageWidth(i17);
        pVar.setMCurrentPageHeight(i18);
        b1 thumbUiLayout2 = pVar.getThumbUiLayout();
        if (thumbUiLayout2 != null) {
            int mCurrentPageWidth = pVar.getMCurrentPageWidth();
            int mCurrentPageHeight = pVar.getMCurrentPageHeight();
            p83.b bVar = thumbUiLayout2.f303383g;
            if (bVar != null) {
                bVar.f325786i = i16;
                float f16 = mCurrentPageWidth;
                float f17 = mCurrentPageHeight;
                float f18 = f16 / f17;
                float f19 = p83.b.f325777q;
                float f26 = f17 / (f16 / f19);
                float f27 = p83.b.f325778r;
                if (f26 > f27) {
                    float f28 = f16 / (f17 / f27);
                    float f29 = p83.b.f325779s;
                    if (f28 > f19) {
                        float f36 = f29 / f18;
                        if (f36 <= f27) {
                            f27 = f36;
                        }
                        bVar.f325788n = f27;
                        bVar.f325787m = f29;
                    } else if (f28 < f29) {
                        bVar.f325788n = f26;
                        bVar.f325787m = f29;
                    } else {
                        bVar.f325788n = f27;
                        bVar.f325787m = f28;
                    }
                } else {
                    bVar.f325788n = f26;
                    bVar.f325787m = f19;
                }
                if (bVar.f325784g != -1 && bVar.f325785h != -1) {
                    bVar.notifyItemChanged(i16);
                }
            }
            RecyclerView recyclerView = thumbUiLayout2.f303384h;
            if (recyclerView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectThumbUI", "applyCurrentThumbnail", "(III)V", "Undefined", "smoothScrollToPosition", "(I)V");
                recyclerView.b1(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectThumbUI", "applyCurrentThumbnail", "(III)V", "Undefined", "smoothScrollToPosition", "(I)V");
            }
        }
        pVar.setMCurrentViewStatus(r1.b(pVar.M, pVar.N));
        if (i17 <= 0 || i18 <= 0 || pVar.getMCurrentViewStatus() == null) {
            return;
        }
        c multiTalkStrokeContext = pVar.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext != null) {
            multiTalkStrokeContext.f303399d = pVar.getMCurrentPageHeight();
        }
        c multiTalkStrokeContext2 = pVar.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext2 != null) {
            multiTalkStrokeContext2.f303398c = pVar.getMCurrentPageWidth();
        }
        c multiTalkStrokeContext3 = pVar.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext3 != null) {
            p1 mCurrentViewStatus = pVar.getMCurrentViewStatus();
            kotlin.jvm.internal.o.d(mCurrentViewStatus);
            int i26 = mCurrentViewStatus.f204357a;
            p1 mCurrentViewStatus2 = pVar.getMCurrentViewStatus();
            kotlin.jvm.internal.o.d(mCurrentViewStatus2);
            multiTalkStrokeContext3.c(1.0f, i26, mCurrentViewStatus2.f204358b, false, false);
        }
        fn0.b bVar2 = new fn0.b(null, null, false, 0, 0, null, null, 0, 0, null, null, null, false, null, null, 0, 65535, null);
        p1 mCurrentViewStatus3 = pVar.getMCurrentViewStatus();
        kotlin.jvm.internal.o.d(mCurrentViewStatus3);
        p1 mCurrentViewStatus4 = pVar.getMCurrentViewStatus();
        kotlin.jvm.internal.o.d(mCurrentViewStatus4);
        int mCurrentPageWidth2 = pVar.getMCurrentPageWidth();
        p1 mCurrentViewStatus5 = pVar.getMCurrentViewStatus();
        kotlin.jvm.internal.o.d(mCurrentViewStatus5);
        int i27 = mCurrentPageWidth2 + mCurrentViewStatus5.f204357a;
        int mCurrentPageHeight2 = pVar.getMCurrentPageHeight();
        p1 mCurrentViewStatus6 = pVar.getMCurrentViewStatus();
        kotlin.jvm.internal.o.d(mCurrentViewStatus6);
        bVar2.f231937o = new Rect(mCurrentViewStatus3.f204357a, mCurrentViewStatus4.f204358b, i27, mCurrentPageHeight2 + mCurrentViewStatus6.f204358b);
        c multiTalkStrokeContext4 = pVar.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext4 != null) {
            multiTalkStrokeContext4.b(bVar2, new m(pVar));
        }
        pVar.s(true);
        b1 thumbUiLayout3 = pVar.getThumbUiLayout();
        if (thumbUiLayout3 != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(pVar.Q + 1);
            sb6.append('/');
            sb6.append(pVar.K);
            String str = sb6.toString();
            kotlin.jvm.internal.o.g(str, "str");
            FrameLayout frameLayout = thumbUiLayout3.f303387k;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            thumbUiLayout3.f303391o = str;
            y0 y0Var = thumbUiLayout3.f303386j;
            if (y0Var != null) {
                y0Var.e(str);
            }
        }
    }

    @Override // com.tencent.xweb.o1
    public void g(int i16, float f16, int i17, int i18, int i19, int i26) {
        i83.h hVar;
        i83.g gVar;
        u2 u2Var;
        v65.g gVar2;
        m2.j("MicroMsg.ScreenFileProjector", "xfile onViewStatusChange " + i16 + " and pageWidth " + i17 + " and pageHeight " + i18 + " and scale " + f16 + " and transX " + i19 + " and " + i26, null);
        c multiTalkStrokeContext = this.f303486a.getMultiTalkStrokeContext();
        if (multiTalkStrokeContext == null || (hVar = multiTalkStrokeContext.f303405j) == null || (gVar = hVar.f268321o) == null || (u2Var = gVar.f268308m) == null || (gVar2 = (v65.g) u2Var.getBaseBoardView()) == null) {
            return;
        }
        Matrix matrix = new Matrix();
        float f17 = f16 * gVar2.I;
        matrix.postScale(f17, f17, 0.0f, 0.0f);
        matrix.postTranslate(i19, i26);
        gVar2.f379539g = matrix;
        gVar2.invalidate();
    }

    @Override // com.tencent.xweb.o1
    public void h(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        b.c(this.f303486a, a.f303355o, null, 2, null);
    }

    @Override // com.tencent.xweb.o1
    public void i() {
    }

    @Override // com.tencent.xweb.o1
    public void onDoubleTap(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
    }
}
