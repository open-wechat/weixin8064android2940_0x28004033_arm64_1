package qq4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gk.u;
import gk.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import nt0.p2;
import qe0.u0;
import ui3.j1;
import vj.k6;
import vj.m6;
import vj.n9;
import vj.p9;
import x90.x;

/* loaded from: classes13.dex */
public class n implements q {

    /* renamed from: a */
    public s65.h f339129a;

    /* renamed from: b */
    public n9 f339130b;

    /* renamed from: c */
    public HashMap f339131c;

    /* renamed from: d */
    public LinkedList f339132d;

    /* renamed from: e */
    public m6 f339133e;

    /* renamed from: f */
    public Bitmap f339134f;

    /* renamed from: o */
    public o f339143o;

    /* renamed from: p */
    public p f339144p;

    /* renamed from: r */
    public w55.f f339146r;

    /* renamed from: t */
    public m f339148t;

    /* renamed from: u */
    public k6 f339149u;

    /* renamed from: v */
    public k6 f339150v;

    /* renamed from: w */
    public boolean f339151w;

    /* renamed from: x */
    public gk.b f339152x;

    /* renamed from: y */
    public u0 f339153y;

    /* renamed from: g */
    public boolean f339135g = true;

    /* renamed from: h */
    public boolean f339136h = true;

    /* renamed from: i */
    public float f339137i = -1.0f;

    /* renamed from: j */
    public boolean f339138j = false;

    /* renamed from: k */
    public int f339139k = -1;

    /* renamed from: l */
    public int f339140l = -1;

    /* renamed from: m */
    public int f339141m = -1;

    /* renamed from: n */
    public int f339142n = -1;

    /* renamed from: q */
    public int f339145q = 0;

    /* renamed from: s */
    public String f339147s = null;

    public n() {
        k6 k6Var = k6.DEFAULT;
        this.f339149u = k6Var;
        this.f339150v = k6Var;
        this.f339151w = false;
        this.f339152x = null;
        this.f339153y = null;
    }

    public static void a(n nVar, boolean z16) {
        if (z16) {
            nVar.getClass();
            nVar.b(p2.f314409v, null);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(nVar.e(), R.anim.df);
            animationLoadAnimation.setAnimationListener(new f(nVar));
            nVar.f339129a.getRubbishView().startAnimation(animationLoadAnimation);
            return;
        }
        if (nVar.f339129a.getConfig().f383232a != p9.VIDEO_COVER) {
            View rubbishView = nVar.f339129a.getRubbishView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.82f));
            Collections.reverse(arrayList);
            ie0.a.d(rubbishView, arrayList.toArray(), "com/tencent/mm/presenter/DrawingPresenter", "setRubbishViewVisible", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            rubbishView.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(rubbishView, "com/tencent/mm/presenter/DrawingPresenter", "setRubbishViewVisible", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        nVar.b(p2.f314410w, null);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(nVar.e(), R.anim.dd);
        animationLoadAnimation2.setAnimationListener(new g(nVar));
        nVar.f339129a.getRubbishView().startAnimation(animationLoadAnimation2);
    }

    public final void b(p2 p2Var, gf0.f fVar) {
        p pVar = this.f339144p;
        if (pVar != null) {
            ((hk3.e) pVar).a(p2Var, fVar);
        }
    }

    public void c() {
        m2.j("MicroMsg.DrawingPresenter", "checkInitArtist: %s", Boolean.valueOf(this.f339151w));
        if (this.f339151w) {
            return;
        }
        this.f339151w = true;
        Iterator it = this.f339132d.iterator();
        while (it.hasNext()) {
            gk.b bVar = (gk.b) it.next();
            if (ArtistCacheManager.a().d(bVar.m())) {
                bVar.s();
                bVar.D(true);
                m2.j("MicroMsg.DrawingPresenter", "[onAttachedToWindow] %s is revert onAlive!", bVar.m());
            }
        }
        if (this.f339129a.getBaseBoardView().e()) {
            this.f339129a.getBaseBoardView().a();
            this.f339129a.getBaseBoardView().invalidate();
        }
    }

    public gk.b d(k6 k6Var) {
        this.f339131c.size();
        this.f339131c.containsKey(k6Var);
        return (gk.b) this.f339131c.get(k6Var);
    }

    public Context e() {
        return this.f339129a.getContext();
    }

    public gk.b f() {
        gk.b bVar = this.f339152x;
        if (bVar != null) {
            return bVar;
        }
        m2.e("MicroMsg.DrawingPresenter", "[getCurArtist] is null!", null);
        return gk.b.f247720p;
    }

    public float g() {
        return this.f339129a.getBaseBoardView().getCurScale();
    }

    public final Rect h(Bitmap bitmap, Rect rect) {
        m2.j("MicroMsg.DrawingPresenter", "[saveEditPhoto] clipRectF:%s w:%s h:%s", rect, Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        if (rect.left < 0) {
            rect.left = 0;
        }
        if (rect.top < 0) {
            rect.top = 0;
        }
        if (rect.bottom < 0) {
            rect.bottom = 0;
        }
        if (rect.right < 0) {
            rect.right = 0;
        }
        if (rect.bottom > bitmap.getHeight()) {
            rect.bottom = bitmap.getHeight();
        }
        if (rect.right > bitmap.getWidth()) {
            rect.right = bitmap.getWidth();
        }
        return rect;
    }

    public List i() {
        ArrayList arrayList = new ArrayList();
        z zVar = (z) d(k6.EMOJI);
        if (zVar != null) {
            ArrayList arrayList2 = new ArrayList();
            ul.g gVar = (ul.g) zVar.d();
            if (gVar == null) {
                m2.s("MicroMsg.EmojiAndTextArtist", "getCurrentEmojiList failed, cache is null!", null);
            } else {
                ListIterator listIteratorF = gVar.f();
                while (listIteratorF.hasPrevious()) {
                    IEmojiInfo iEmojiInfo = ((gf0.f) listIteratorF.previous()).f237916f;
                    if (iEmojiInfo != null) {
                        arrayList2.add(iEmojiInfo);
                    }
                }
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public float j() {
        return this.f339129a.getBaseBoardView().getInitScale();
    }

    public final Bitmap k(Bitmap bitmap, Rect rect, float f16, BitmapFactory.Options options, Matrix matrix) {
        Bitmap bitmapCreateBitmap;
        try {
            if (bitmap.getWidth() - rect.width() > 9 || bitmap.getHeight() - rect.height() > 9) {
                int i16 = rect.left;
                int i17 = rect.top;
                int iWidth = rect.width();
                int iHeight = rect.height();
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(Boolean.TRUE);
                aVar.c(matrix);
                aVar.c(Integer.valueOf(iHeight));
                aVar.c(Integer.valueOf(iWidth));
                aVar.c(Integer.valueOf(i17));
                aVar.c(Integer.valueOf(i16));
                aVar.c(bitmap);
                Object obj = new Object();
                ie0.a.d(obj, aVar.b(), "com/tencent/mm/presenter/DrawingPresenter", "getSafeResultBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;FLandroid/graphics/BitmapFactory$Options;Landroid/graphics/Matrix;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/presenter/DrawingPresenter", "getSafeResultBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;FLandroid/graphics/BitmapFactory$Options;Landroid/graphics/Matrix;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            } else {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                je0.a aVar2 = new je0.a();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                aVar2.c(Boolean.TRUE);
                aVar2.c(matrix);
                aVar2.c(Integer.valueOf(height));
                aVar2.c(Integer.valueOf(width));
                aVar2.c(0);
                aVar2.c(0);
                aVar2.c(bitmap);
                Object obj2 = new Object();
                ie0.a.d(obj2, aVar2.b(), "com/tencent/mm/presenter/DrawingPresenter", "getSafeResultBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;FLandroid/graphics/BitmapFactory$Options;Landroid/graphics/Matrix;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/presenter/DrawingPresenter", "getSafeResultBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;FLandroid/graphics/BitmapFactory$Options;Landroid/graphics/Matrix;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            }
        } catch (OutOfMemoryError e16) {
            m2.n("MicroMsg.DrawingPresenter", e16, "", new Object[0]);
            float f17 = 1920.0f / options.outHeight;
            float f18 = 1920.0f / options.outWidth;
            if (f17 <= f18) {
                f17 = f18;
            }
            matrix.reset();
            matrix.postScale(f17, f17, 0.0f, 0.0f);
            matrix.postRotate(-f16);
            if (bitmap.getWidth() - rect.width() > 9 || bitmap.getHeight() - rect.height() > 9) {
                int i18 = rect.left;
                int i19 = rect.top;
                int iWidth2 = rect.width();
                int iHeight2 = rect.height();
                je0.a aVar3 = new je0.a();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                aVar3.c(Boolean.TRUE);
                aVar3.c(matrix);
                aVar3.c(Integer.valueOf(iHeight2));
                aVar3.c(Integer.valueOf(iWidth2));
                aVar3.c(Integer.valueOf(i19));
                aVar3.c(Integer.valueOf(i18));
                aVar3.c(bitmap);
                Object obj3 = new Object();
                ie0.a.d(obj3, aVar3.b(), "com/tencent/mm/presenter/DrawingPresenter", "getSafeResultBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;FLandroid/graphics/BitmapFactory$Options;Landroid/graphics/Matrix;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar3.a(0), ((Integer) aVar3.a(1)).intValue(), ((Integer) aVar3.a(2)).intValue(), ((Integer) aVar3.a(3)).intValue(), ((Integer) aVar3.a(4)).intValue(), (Matrix) aVar3.a(5), ((Boolean) aVar3.a(6)).booleanValue());
                ie0.a.e(obj3, bitmapCreateBitmap, "com/tencent/mm/presenter/DrawingPresenter", "getSafeResultBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;FLandroid/graphics/BitmapFactory$Options;Landroid/graphics/Matrix;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            } else {
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                je0.a aVar4 = new je0.a();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                aVar4.c(Boolean.TRUE);
                aVar4.c(matrix);
                aVar4.c(Integer.valueOf(height2));
                aVar4.c(Integer.valueOf(width2));
                aVar4.c(0);
                aVar4.c(0);
                aVar4.c(bitmap);
                Object obj4 = new Object();
                ie0.a.d(obj4, aVar4.b(), "com/tencent/mm/presenter/DrawingPresenter", "getSafeResultBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;FLandroid/graphics/BitmapFactory$Options;Landroid/graphics/Matrix;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar4.a(0), ((Integer) aVar4.a(1)).intValue(), ((Integer) aVar4.a(2)).intValue(), ((Integer) aVar4.a(3)).intValue(), ((Integer) aVar4.a(4)).intValue(), (Matrix) aVar4.a(5), ((Boolean) aVar4.a(6)).booleanValue());
                ie0.a.e(obj4, bitmapCreateBitmap, "com/tencent/mm/presenter/DrawingPresenter", "getSafeResultBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;FLandroid/graphics/BitmapFactory$Options;Landroid/graphics/Matrix;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            }
        }
        m2.j("MicroMsg.DrawingPresenter", "getSafeResultBitmap: result bitmap:[w:%d,h:%d], src bitmap:[w:%d,h:%d], clipRect:[w:%d,h:%d, left:%d, top:%d], rotation:%s", Integer.valueOf(bitmapCreateBitmap.getWidth()), Integer.valueOf(bitmapCreateBitmap.getHeight()), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Integer.valueOf(rect.width()), Integer.valueOf(rect.height()), Integer.valueOf(rect.left), Integer.valueOf(rect.top), Float.valueOf(f16));
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x03ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(vj.n9 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qq4.n.l(vj.n9):void");
    }

    public boolean m() {
        return f().m() != gk.a.CROP_PHOTO && this.f339135g;
    }

    public void n() {
        m2.j("MicroMsg.DrawingPresenter", "onCancelTextEdit: ", null);
        this.f339129a.setFooterVisible(true);
        x(false);
    }

    public void o() {
        Iterator it = this.f339132d.iterator();
        while (it.hasNext()) {
            ((gk.b) it.next()).v();
        }
        this.f339132d.clear();
        this.f339131c.clear();
        m2.j("MicroMsg.DrawingPresenter", "onDestroy: ", null);
    }

    public void p(Canvas canvas) {
        Iterator it = this.f339132d.iterator();
        while (it.hasNext()) {
            gk.b bVar = (gk.b) it.next();
            if (bVar.f247726f && bVar.f247725e) {
                if (f().m() == bVar.m()) {
                    bVar.x(canvas);
                } else {
                    canvas.save();
                    canvas.clipRect(this.f339129a.getBaseBoardView().getAliveRect());
                    bVar.u(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public gf0.f q(IEmojiInfo iEmojiInfo) {
        z zVar = (z) d(k6.EMOJI);
        if (zVar == null) {
            return null;
        }
        m2.j("MicroMsg.EmojiAndTextArtist", "[addEmojiItem] item:%s", iEmojiInfo);
        ul.g gVar = (ul.g) zVar.d();
        if (gVar == null) {
            m2.s("MicroMsg.EmojiAndTextArtist", "cache is null!", null);
            return null;
        }
        zVar.R();
        zVar.P();
        zVar.D(false);
        Rect rectC = zVar.c();
        gf0.f fVar = new gf0.f(a3.f181960a, zVar.h(), gVar.T(true) + "", iEmojiInfo, rectC, zVar.f247724d);
        fVar.y(true);
        float[] fArrG = zVar.G();
        fVar.g(fArrG[0], fArrG[1], ((n) zVar.f247721a).j() / ((n) zVar.f247721a).g(), (int) zVar.i());
        fVar.z(fArrG[0], fArrG[1]);
        if (zVar.l() != null) {
            gf0.f fVar2 = new gf0.f(a3.f181960a, zVar.h(), gVar.T(true) + "", iEmojiInfo, rectC, zVar.f247724d);
            fVar2.y(true);
            fVar2.g(fArrG[0], fArrG[1], ((n) zVar.f247721a).j() / ((n) zVar.f247721a).g(), (int) zVar.i());
            fVar2.z(fArrG[0], fArrG[1]);
            qe0.z zVar2 = zVar.l().f335957i;
            qe0.p pVar = qe0.p.f335925d;
            zVar2.getClass();
            String str = ((qe0.k) zVar2.f335988a.getLast()).f335897b;
            qe0.m mVar = (qe0.m) zVar2.f335994g.get(str);
            m2.j("MicroMsg.ImproveEditPhotoDataModel", "updateLatestEmojiData >> " + pVar + ", " + str, null);
            if (mVar != null) {
                mVar.f335913e = fVar2;
                mVar.f335911c = pVar;
                fVar2.f237931x = str;
            }
            fVar.f237931x = str;
        }
        gVar.add(fVar);
        zVar.q();
        zVar.O();
        return fVar;
    }

    public void r(String str, int i16, int i17, String str2) {
        s(str, i16, i17, str2, false, 0.0f, true, true, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void s(String str, int i16, int i17, String str2, boolean z16, float f16, boolean z17, boolean z18, int i18) {
        gf0.f fVar;
        gf0.f fVar2;
        gf0.f fVar3;
        m2.j("MicroMsg.DrawingPresenter", "onFinishTextEdit: ", null);
        if (TextUtils.isEmpty(str)) {
            m2.s("MicroMsg.DrawingPresenter", "onFinishTextEdit: text empty", null);
            return;
        }
        x(false);
        this.f339129a.setFooterVisible(true);
        gk.b bVarF = f();
        if (bVarF.m() == gk.a.EMOJI_AND_TEXT || bVarF.m() == gk.a.STICKER) {
            z zVar = (z) bVarF;
            EditText editText = (EditText) this.f339129a.getTextEditView().findViewById(R.id.o4a);
            if (editText.getTag() == null || !(editText.getTag() instanceof gf0.h)) {
                x xVar = (x) n0.c(x.class);
                Context contextE = e();
                ((w90.e) xVar).getClass();
                SpannableString spannableStringI = a0.i(contextE, str);
                m2.j("MicroMsg.EmojiAndTextArtist", "[addItem] text:%s", spannableStringI);
                if (!x8.J0(spannableStringI)) {
                    ul.g gVar = (ul.g) zVar.d();
                    if (gVar == null) {
                        m2.s("MicroMsg.EmojiAndTextArtist", "cache is null!", null);
                        fVar2 = null;
                    } else {
                        zVar.R();
                        zVar.P();
                        zVar.D(false);
                        Rect rectC = zVar.c();
                        gf0.f fVarK = zVar.K(a3.f181960a, zVar.h(), gVar.T(true) + "", rectC, zVar.f247724d, spannableStringI, i16, i17, str2);
                        fVarK.y(true);
                        fVarK.f237929v = true;
                        fVarK.f237930w = z18;
                        zVar.T(fVarK, z16, f16, z17, i18);
                        float[] fArrG = zVar.G();
                        fVarK.g(fArrG[0], fArrG[1], ((n) zVar.f247721a).j() / ((n) zVar.f247721a).g(), (int) zVar.i());
                        fVarK.z(fArrG[0], fArrG[1]);
                        if (zVar.l() != null) {
                            fVar = fVarK;
                            gf0.f fVarK2 = zVar.K(a3.f181960a, zVar.h(), gVar.T(true) + "", rectC, zVar.f247724d, spannableStringI, i16, i17, str2);
                            fVarK2.y(true);
                            fVarK2.f237929v = true;
                            fVarK2.f237930w = z18;
                            zVar.T(fVarK2, z16, f16, z17, i18);
                            fVarK2.g(fArrG[0], fArrG[1], ((n) zVar.f247721a).j() / ((n) zVar.f247721a).g(), (int) zVar.i());
                            fVarK2.z(fArrG[0], fArrG[1]);
                            fVar2 = null;
                            fVar.f237931x = zVar.l().f335957i.i(qe0.p.f335925d, (gf0.p) fVarK2, null);
                        } else {
                            fVar = fVarK;
                            fVar2 = null;
                        }
                        gVar.add(fVar);
                        zVar.q();
                        zVar.O();
                    }
                }
                editText.setTag(fVar2);
            } else {
                gf0.f fVar4 = (gf0.f) editText.getTag();
                x xVar2 = (x) n0.c(x.class);
                Context contextE2 = e();
                ((w90.e) xVar2).getClass();
                SpannableString spannableStringI2 = a0.i(contextE2, str);
                ul.g gVar2 = (ul.g) zVar.d();
                if (gVar2 == null) {
                    m2.s("MicroMsg.EmojiAndTextArtist", "cache is null!", null);
                } else if (fVar4 instanceof gf0.h) {
                    m2.j("MicroMsg.EmojiAndTextArtist", "updateTextItem: ", null);
                    gVar2.b(fVar4.s());
                    fVar4.y(true);
                    fVar4.f237929v = true;
                    fVar4.f237930w = z18;
                    gf0.h hVar = (gf0.h) fVar4;
                    hVar.c(z16);
                    hVar.b(i18);
                    zVar.R();
                    zVar.P();
                    zVar.D(true);
                    if (!x8.J0(spannableStringI2)) {
                        Rect rectC2 = zVar.c();
                        gf0.f fVarK3 = zVar.K(a3.f181960a, zVar.h(), gVar2.T(true) + "", rectC2, zVar.f247724d, spannableStringI2, i16, i17, str2);
                        fVarK3.y(true);
                        fVarK3.f237930w = z18;
                        zVar.T(fVarK3, z16, f16, z17, i18);
                        PointF pointF = fVar4.f237920m;
                        fVarK3.g(pointF.x, pointF.y, ((n) zVar.f247721a).j() / ((n) zVar.f247721a).g(), fVar4.f237921n);
                        zVar.Q(fVarK3, fVar4.f237922o);
                        fVarK3.z(zVar.f247723c.width() * 0.5f, zVar.f247723c.height() * 0.5f);
                        if (zVar.l() != null) {
                            fVar3 = fVarK3;
                            gf0.f fVarK4 = zVar.K(a3.f181960a, zVar.h(), gVar2.T(true) + "", rectC2, zVar.f247724d, spannableStringI2, i16, i17, str2);
                            fVarK4.y(true);
                            fVarK4.f237930w = z18;
                            zVar.T(fVarK4, z16, f16, z17, i18);
                            fVarK4.g(pointF.x, pointF.y, ((n) zVar.f247721a).j() / ((n) zVar.f247721a).g(), fVar4.f237921n);
                            zVar.Q(fVarK4, fVar4.f237922o);
                            fVarK4.z(zVar.f247723c.width() * 0.5f, zVar.f247723c.height() * 0.5f);
                            fVar3.f237931x = zVar.l().f335957i.i(qe0.p.f335927f, (gf0.p) fVarK4, fVar4.f237931x);
                        } else {
                            fVar3 = fVarK3;
                        }
                        gVar2.add(fVar3);
                    }
                    zVar.q();
                    zVar.O();
                } else {
                    m2.s("MicroMsg.EmojiAndTextArtist", "updateTextItem: not text item", null);
                }
            }
            fVar2 = null;
            editText.setTag(fVar2);
        } else {
            fVar2 = null;
        }
        b(p2.f314396f, fVar2);
    }

    public void t() {
        if (this.f339129a.getBaseFooterView().f421171z) {
            return;
        }
        m2.j("MicroMsg.DrawingPresenter", "onLaunchTextEdit: ", null);
        ((EditText) this.f339129a.getTextEditView().findViewById(R.id.o4a)).setTextColor(x65.c.D[0]);
        x(true);
        this.f339129a.setFooterVisible(false);
    }

    public boolean u(MotionEvent motionEvent) {
        boolean zW;
        o oVar;
        gk.b bVar;
        gk.a aVarM = f().m();
        gk.a aVar = gk.a.CROP_PHOTO;
        if (aVarM == aVar || f().m() == gk.a.CROP_VIDEO) {
            zW = false;
        } else {
            HashMap map = this.f339131c;
            k6 k6Var = k6.TEXT;
            if (map.containsKey(k6Var)) {
                bVar = (gk.b) this.f339131c.get(k6Var);
            } else {
                HashMap map2 = this.f339131c;
                k6 k6Var2 = k6.EMOJI;
                if (map2.containsKey(k6Var2)) {
                    bVar = (gk.b) this.f339131c.get(k6Var2);
                } else {
                    HashMap map3 = this.f339131c;
                    k6 k6Var3 = k6.STICKER;
                    bVar = map3.containsKey(k6Var3) ? (gk.b) this.f339131c.get(k6Var3) : null;
                }
            }
            zW = bVar != null ? bVar.w(motionEvent) : false;
            if (zW) {
                this.f339152x = bVar;
            }
            motionEvent.getAction();
        }
        if (!zW) {
            this.f339152x = (gk.b) this.f339131c.get(this.f339129a.getBaseFooterView().getCurFeatureType());
            Iterator it = this.f339132d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                gk.b bVar2 = (gk.b) it.next();
                if (bVar2.m() != gk.a.EMOJI_AND_TEXT && bVar2.m() != gk.a.STICKER && bVar2.w(motionEvent)) {
                    zW = true;
                    break;
                }
            }
            if (!zW && (oVar = this.f339143o) != null) {
                GestureDetector gestureDetector = ((j1) oVar).f373135a.D;
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Collections.reverse(arrayList);
                ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout$loadCurrentPage$3", "onDispatchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
                ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/recordvideo/plugin/parent/RecordEditPhotoPluginLayout$loadCurrentPage$3", "onDispatchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            }
        }
        if (f().m() == aVar) {
            u uVar = (u) f();
            if (this.f339138j) {
                if (motionEvent.getAction() == 0) {
                    uVar.D = true;
                } else if (motionEvent.getAction() == 1) {
                    uVar.D = false;
                }
            }
        }
        if (!zW) {
            b(p2.f314407t, null);
        }
        return zW;
    }

    public void v(int i16) {
        gk.b bVar = this.f339152x;
        if (bVar == null || bVar.m() != gk.a.EMOJI_AND_TEXT) {
            return;
        }
        ((z) this.f339152x).M.getClass();
        m2.j("MicroMsg.ImproveEditRotateHelper", "setMinSafeRotate >> " + i16, null);
    }

    public void w(int i16, int i17) {
        m2.j("MicroMsg.DrawingPresenter", "setOutputSize width:%d height:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f339139k = i16;
        this.f339140l = i17;
    }

    public final void x(boolean z16) {
        m2.j("MicroMsg.DrawingPresenter", "setTextEditViewVisible: isShow=[%b]", Boolean.valueOf(z16));
        if (z16) {
            b(p2.f314394d, null);
        } else {
            b(p2.f314395e, null);
        }
        if (!z16) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(e(), R.anim.dd);
            animationLoadAnimation.setAnimationListener(new e(this));
            this.f339129a.getTextEditView().startAnimation(animationLoadAnimation);
            return;
        }
        View textEditView = this.f339129a.getTextEditView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(textEditView, arrayList.toArray(), "com/tencent/mm/presenter/DrawingPresenter", "setTextEditViewVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textEditView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(textEditView, "com/tencent/mm/presenter/DrawingPresenter", "setTextEditViewVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(e(), R.anim.df);
        animationLoadAnimation2.setAnimationListener(new d(this));
        this.f339129a.getTextEditView().startAnimation(animationLoadAnimation2);
    }
}
