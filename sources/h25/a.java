package h25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.pluginsdk.model.x1;
import dl.d4;

/* loaded from: classes3.dex */
public final class a extends k43.k implements w43.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public void K3(l43.k mediaInfo) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        if (mediaInfo.getType() == l43.t.f295717e) {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            x1.g(doFavoriteEvent, getActivity().getIntent().getIntExtra("key_favorite_source_type", 1), mediaInfo.f());
            d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212569m = 10;
            d4Var.f212565i = getActivity();
            doFavoriteEvent.e();
        }
    }
}
