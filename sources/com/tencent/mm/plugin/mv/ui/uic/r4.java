package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Intent;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.mv.model.flex.MusicMvFlexLiveList;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v4 f142589d;

    /* renamed from: e */
    public final /* synthetic */ Intent f142590e;

    /* renamed from: f */
    public final /* synthetic */ int f142591f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(v4 v4Var, Intent intent, int i16, Continuation continuation) {
        super(2, continuation);
        this.f142589d = v4Var;
        this.f142590e = intent;
        this.f142591f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r4(this.f142589d, this.f142590e, this.f142591f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r4 r4Var = (r4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Intent intent;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v4 v4Var = this.f142589d;
        v4Var.getClass();
        if (this.f142591f == -1 && (intent = this.f142590e) != null) {
            String stringExtra = intent.getStringExtra("KEY_RECORD_VIDEO_PATH");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra2 = intent.getStringExtra("KEY_RECORD_VIDEO_THUMB_PATH");
            String str = stringExtra2 != null ? stringExtra2 : "";
            boolean zK = com.tencent.mm.vfs.w6.k(stringExtra);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFlexEditUIC", "takePhotoFinished, videoPath:" + stringExtra + ", videoExist:" + zK + ", thumbPath:" + str + ", thumbExist:" + com.tencent.mm.vfs.w6.k(str), null);
            if (zK) {
                ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
                com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(stringExtra, true);
                xa3.q qVar = new xa3.q();
                qVar.f421952g = 3;
                qVar.f421955m = new xa3.g(str, stringExtra);
                xa3.p pVar = new xa3.p(stringExtra + '_' + stringExtra.hashCode(), stringExtra, bVarC.f152630a, 0, 0, 24, null);
                pVar.f421941d = bVarC.f152632c;
                pVar.f421942e = bVarC.f152633d;
                qVar.f421956n = pVar;
                xa3.g0 g0Var = xa3.g0.f421913a;
                xa3.g0.f421915c = 1;
                MusicMvFlexLiveList musicMvFlexLiveList = v4Var.f142676h;
                g0Var.b(musicMvFlexLiveList.f143239o.size(), qVar);
                ya3.c cVar = new ya3.c("local_-1", 3, System.currentTimeMillis(), 0);
                cVar.f433459h = new ya3.a(0L, 0L, null, null, 0, 0, 63, null);
                GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = new GalleryItem$VideoMediaItem();
                galleryItem$VideoMediaItem.f130059w = bVarC.f152630a;
                int i16 = bVarC.f152631b;
                galleryItem$VideoMediaItem.f130061y = bVarC.f152632c;
                galleryItem$VideoMediaItem.f130060x = bVarC.f152633d;
                galleryItem$VideoMediaItem.f130062z = i16;
                galleryItem$VideoMediaItem.f130043d = stringExtra;
                galleryItem$VideoMediaItem.f130046g = str;
                long jCurrentTimeMillis = System.currentTimeMillis();
                galleryItem$VideoMediaItem.f130048i = jCurrentTimeMillis;
                ya3.a aVar2 = cVar.f433459h;
                if (aVar2 != null) {
                    aVar2.f433449c = str;
                }
                if (aVar2 != null) {
                    aVar2.f433447a = -1L;
                }
                if (aVar2 != null) {
                    aVar2.f433448b = jCurrentTimeMillis;
                }
                if (aVar2 != null) {
                    aVar2.f433450d = galleryItem$VideoMediaItem;
                }
                cVar.f433461m = galleryItem$VideoMediaItem.f130059w;
                MvvmList.p(musicMvFlexLiveList, cVar, false, 2, null);
                musicMvFlexLiveList.C();
                v4Var.f142674f.postValue(1);
            }
        }
        return oh5.f0.f319900a;
    }
}
