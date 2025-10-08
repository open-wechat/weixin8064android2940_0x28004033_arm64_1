package pi3;

import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.os.Parcelable;
import android.os.SystemClock;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigC2CModifyPicKeepUserCommentInExifInfo;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f327674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f327675e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q2 f327676f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f327677g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f327678h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f327679i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f327680m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(Bitmap bitmap, q2 q2Var, long j16, ArrayList arrayList, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f327675e = bitmap;
        this.f327676f = q2Var;
        this.f327677g = j16;
        this.f327678h = arrayList;
        this.f327679i = z16;
        this.f327680m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s1(this.f327675e, this.f327676f, this.f327677g, this.f327678h, this.f327679i, this.f327680m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f327674d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            yi3.h hVar = yi3.h.f437076a;
            Bitmap bitmap = this.f327675e;
            hVar.n("KEY_CROP_MEDIA_WIDTH_INT", new Integer(bitmap.getWidth()));
            hVar.n("KEY_CROP_MEDIA_HEIGHT_INT", new Integer(bitmap.getHeight()));
            hVar.h();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "photo width: " + bitmap.getWidth() + "  height:" + bitmap.getHeight(), null);
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            q2 q2Var = this.f327676f;
            RecordConfigProvider recordConfigProvider = q2Var.f327653n;
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, compressFormat, recordConfigProvider != null ? recordConfigProvider.E : null, true);
            StringBuilder sb6 = new StringBuilder("saveBitmapToImage  cost:");
            sb6.append(SystemClock.elapsedRealtime() - this.f327677g);
            sb6.append("  path:");
            RecordConfigProvider recordConfigProvider2 = q2Var.f327653n;
            sb6.append(recordConfigProvider2 != null ? recordConfigProvider2.E : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", sb6.toString(), null);
            boolean z16 = false;
            q2Var.A = false;
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            for (IEmojiInfo iEmojiInfo : this.f327678h) {
                if (iEmojiInfo != null && iEmojiInfo.m0() != null) {
                    arrayList.add(iEmojiInfo.m0());
                }
            }
            gi3.e.f247261c.f247263b.putParcelableArrayList("key_edit_safe_strategy_emotion_info_list", arrayList);
            RecordConfigProvider recordConfigProvider3 = q2Var.f327653n;
            String str = recordConfigProvider3 != null ? recordConfigProvider3.E : null;
            if (str == null) {
                str = "";
            }
            vj.e0.b(str, arrayList);
            kk3.c0 c0Var = kk3.c0.f290904a;
            RecordConfigProvider recordConfigProvider4 = q2Var.f327653n;
            fn0.b bVar = q2Var.f327654o;
            boolean z17 = bVar != null && bVar.f231925c;
            boolean z18 = this.f327679i;
            c0Var.t(recordConfigProvider4, z17, z18);
            if (qy1.d.g().c(new RepairerConfigC2CModifyPicKeepUserCommentInExifInfo()) == 1) {
                qq4.q qVar = q2Var.f327655p;
                if (qVar instanceof qq4.n) {
                    kotlin.jvm.internal.o.e(qVar, "null cannot be cast to non-null type com.tencent.mm.presenter.DrawingPresenter");
                    String str2 = ((qq4.n) qVar).f339147s;
                    if (str2 != null && !str2.isEmpty()) {
                        z16 = true;
                    }
                    if (z16) {
                        qq4.q qVar2 = q2Var.f327655p;
                        kotlin.jvm.internal.o.e(qVar2, "null cannot be cast to non-null type com.tencent.mm.presenter.DrawingPresenter");
                        String str3 = ((qq4.n) qVar2).f339147s;
                        RecordConfigProvider recordConfigProvider5 = q2Var.f327653n;
                        String str4 = recordConfigProvider5 != null ? recordConfigProvider5.E : null;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String strI = w6.i(str4, true);
                        if (strI != null) {
                            ExifInterface exifInterface = new ExifInterface(strI);
                            exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_USER_COMMENT, str3);
                            exifInterface.saveAttributes();
                        }
                    }
                }
            }
            yi3.d dVar = yi3.d.f437062a;
            RecordConfigProvider recordConfigProvider6 = q2Var.f327653n;
            String str5 = recordConfigProvider6 != null ? recordConfigProvider6.D : null;
            if (str5 == null) {
                str5 = "";
            }
            yi3.d.f437066e = dVar.b(str5);
            RecordConfigProvider recordConfigProvider7 = q2Var.f327653n;
            String str6 = recordConfigProvider7 != null ? recordConfigProvider7.E : null;
            yi3.d.f437067f = dVar.b(str6 != null ? str6 : "");
            SystemClock.elapsedRealtime();
            arrayList.size();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            r1 r1Var = new r1(q2Var, z18, this.f327680m, null);
            this.f327674d = 1;
            if (kotlinx.coroutines.l.g(f3Var, r1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
