package dv;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.pigeon.biz.BizPhotoExtInfo;
import com.tencent.pigeon.biz.BizSelectPhotoInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;
import wq4.xh2;

/* loaded from: classes4.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f216199d;

    /* renamed from: e, reason: collision with root package name */
    public int f216200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f216201f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f216202g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f216203h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List list, Context context, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f216201f = list;
        this.f216202g = context;
        this.f216203h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f216201f, this.f216202g, this.f216203h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.coroutines.Continuation] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        String str;
        Object next;
        LinkedList linkedList;
        BizPhotoExtInfo bizPhotoExtInfo;
        LinkedList linkedList2;
        BizPhotoExtInfo bizPhotoExtInfo2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f216200e;
        List list = this.f216201f;
        int i17 = 1;
        Object[] objArr = null;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("handleResult: size=");
            sb6.append(list != null ? new Integer(list.size()) : null);
            m2.j("MicroMsg.BizFlutterSelectPhotoHandler", sb6.toString(), null);
            h0Var = new h0();
            p pVar = p.f216225a;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (!((LinkedHashMap) p.f216226b).keySet().contains((String) next)) {
                        break;
                    }
                }
                str = (String) next;
            } else {
                str = null;
            }
            if (!(str == null)) {
                o0 o0Var = p1.f293214a;
                f3 f3Var = b0.f293133a;
                e eVar = new e(h0Var, this.f216202g, null);
                this.f216199d = h0Var;
                this.f216200e = 1;
                if (kotlinx.coroutines.l.g(f3Var, eVar, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            h0Var = (h0) this.f216199d;
            ResultKt.throwOnFailure(obj);
        }
        LinkedList linkedList3 = new LinkedList();
        if (list != null) {
            int i18 = 0;
            for (Object obj2 : list) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                String str2 = (String) obj2;
                String str3 = p.f216228d;
                if (!w6.k(str3)) {
                    w6.v(str3);
                }
                if (x8.K0(str2)) {
                    m2.e("MicroMsg.BizFlutterSelectPhotoHandler", "handleResult: index=" + i18 + ", failed", objArr);
                } else if (w6.k(str2)) {
                    int length = str2.length() - i17;
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 <= length) {
                        int i28 = kotlin.jvm.internal.o.i(str2.charAt(i27 == 0 ? i26 : length), 32) <= 0 ? i17 : 0;
                        if (i27 != 0) {
                            if (i28 == 0) {
                                break;
                            }
                            length--;
                        } else if (i28 == 0) {
                            i27 = i17;
                        } else {
                            i26++;
                        }
                    }
                    String strB = mt4.g.b(wm5.c.c(str2.subSequence(i26, length + 1).toString()));
                    p pVar2 = p.f216225a;
                    String strB2 = pVar2.b(str2);
                    String strConcat = "image_".concat(strB2);
                    String str4 = p.f216228d + strConcat;
                    m2.j("MicroMsg.BizFlutterSelectPhotoHandler", "handleResult: index=" + i18 + ", path=" + str2 + ", postPath=" + str4, objArr);
                    pVar2.a(str2, strConcat);
                    if (w6.k(str4)) {
                        l lVar = l.f216220a;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        com.tencent.mm.graphics.e.d(str4, options);
                        Point point = new Point(options.outWidth, options.outHeight);
                        xh2 xh2Var = new xh2();
                        xh2Var.set(16, Integer.valueOf(point.x));
                        xh2Var.set(17, Integer.valueOf(point.y));
                        Exif exifFromFile = Exif.fromFile(str2);
                        if (exifFromFile != null) {
                            if (exifFromFile.getGlobalLocation() != null) {
                                linkedList = linkedList3;
                                bizPhotoExtInfo2 = new BizPhotoExtInfo(new Double(exifFromFile.latitude), new Double(exifFromFile.longitude), null, null, 12, null);
                            } else {
                                linkedList = linkedList3;
                                bizPhotoExtInfo2 = null;
                            }
                            bizPhotoExtInfo = bizPhotoExtInfo2;
                        } else {
                            linkedList = linkedList3;
                            bizPhotoExtInfo = null;
                        }
                        linkedList2 = linkedList;
                        linkedList2.add(new BizSelectPhotoInfo(strB2 + '_' + i18, new r6(str4).o(), new Long(point.x), new Long(point.y), bizPhotoExtInfo, strB));
                        linkedList3 = linkedList2;
                        i18 = i19;
                        i17 = 1;
                        objArr = null;
                    } else {
                        m2.j("MicroMsg.BizFlutterSelectPhotoHandler", "select image is not exist, path: ".concat(str2), objArr);
                    }
                } else {
                    m2.j("MicroMsg.BizFlutterSelectPhotoHandler", "select file is not exist, path: " + str2, objArr);
                }
                linkedList2 = linkedList3;
                linkedList3 = linkedList2;
                i18 = i19;
                i17 = 1;
                objArr = null;
            }
        }
        ?? r36 = objArr;
        o0 o0Var2 = p1.f293214a;
        f3 f3Var2 = b0.f293133a;
        f fVar = new f(h0Var, this.f216203h, linkedList3, r36);
        this.f216199d = r36;
        this.f216200e = 2;
        if (kotlinx.coroutines.l.g(f3Var2, fVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
