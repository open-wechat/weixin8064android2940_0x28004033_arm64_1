package bb3;

import android.content.Intent;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerPreviewUI;
import com.tencent.mm.plugin.mv.ui.MusicMvRouterUI;
import com.tencent.mm.plugin.mv.ui.free.MusicMvFreeMakerPreviewUI;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes2.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f14006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvRouterUI f14007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MusicMvRouterUI f14008f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(MusicMvRouterUI musicMvRouterUI, MusicMvRouterUI musicMvRouterUI2, Continuation continuation) {
        super(2, continuation);
        this.f14007e = musicMvRouterUI;
        this.f14008f = musicMvRouterUI2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f14007e, this.f14008f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14006d;
        MusicMvRouterUI musicMvRouterUI = this.f14007e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f14006d = 1;
            int i17 = MusicMvRouterUI.f142074h;
            musicMvRouterUI.getClass();
            obj = kotlinx.coroutines.l.g(p1.f293216c, new d1(musicMvRouterUI, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                musicMvRouterUI.finish();
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MusicMvRouterUI musicMvRouterUI2 = this.f14008f;
        Intent intent = zBooleanValue ? new Intent(musicMvRouterUI2, (Class<?>) MusicMvFreeMakerPreviewUI.class) : new Intent(musicMvRouterUI2, (Class<?>) MusicMvMakerPreviewUI.class);
        byte[] byteArrayExtra = musicMvRouterUI.getIntent().getByteArrayExtra("key_track_data");
        if (byteArrayExtra != null) {
            intent.putExtra("key_track_data", byteArrayExtra);
        }
        ah0.v.g(intent, musicMvRouterUI.getIntent(), "key_mv_music_duration", 0);
        ah0.v.g(intent, musicMvRouterUI.getIntent(), "key_mv_from_scene", 0);
        ah0.v.g(intent, musicMvRouterUI.getIntent(), "key_mv_enter_maker_ui_from_scene", 0);
        MusicMvRouterUI musicMvRouterUI3 = this.f14007e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(musicMvRouterUI3, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvRouterUI$createPreviewMv$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        musicMvRouterUI3.startActivity((Intent) arrayList.get(0));
        ie0.a.f(musicMvRouterUI3, "com/tencent/mm/plugin/mv/ui/MusicMvRouterUI$createPreviewMv$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        this.f14006d = 2;
        if (kotlinx.coroutines.j1.b(500L, this) == aVar) {
            return aVar;
        }
        musicMvRouterUI.finish();
        return oh5.f0.f319900a;
    }
}
