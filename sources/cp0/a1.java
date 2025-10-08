package cp0;

import android.app.Activity;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;
import js0.m7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204713d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204714e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f204714e = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f204714e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204713d;
        i1 i1Var = this.f204714e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f204713d = 1;
            if (y8.k4(y8VarG3, false, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m7 m7Var = (m7) i1Var.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.b3(m7Var, null), 3, null);
        Intent intent = new Intent();
        intent.setClassName(i1Var.getContext(), "com.tencent.mm.plugin.finder.ui.FinderAlbumUI");
        intent.putExtra("key_can_select_video_and_pic", false);
        intent.putExtra("is_hide_album_footer", true);
        intent.putExtra("show_header_view", false);
        intent.putExtra("max_select_count", 99);
        intent.putExtra("query_source_type", 38);
        intent.putExtra("query_media_type", 3);
        intent.putExtra("album_video_max_duration", 300);
        intent.putExtra("album_video_min_duration", 1);
        intent.putExtra("key_max_video_duration", ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ca() - 1);
        Activity context = i1Var.getContext();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(2222);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipPanelUIC$onAppendAssetsButtonClicked$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        return oh5.f0.f319900a;
    }
}
