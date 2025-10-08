package rv2;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.game.media.GameRecommendVideoFragment;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameRecommendVideoFragment f349821d;

    public g2(GameRecommendVideoFragment gameRecommendVideoFragment) {
        this.f349821d = gameRecommendVideoFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GameRecommendVideoFragment$onViewCreated$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameRecommendVideoFragment gameRecommendVideoFragment = this.f349821d;
        yt2.e0 videoAlbumItem = gameRecommendVideoFragment.f131633d;
        FragmentActivity activity = gameRecommendVideoFragment.getActivity();
        kotlin.jvm.internal.o.g(videoAlbumItem, "videoAlbumItem");
        if (activity != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("createTimeSec", videoAlbumItem.f439376e);
            yt2.f0 f0Var = videoAlbumItem.f439378g;
            if (f0Var != null) {
                jSONObject.put("duration", f0Var.f439403i);
                jSONObject.put("subTitle", f0Var.f439405n);
                jSONObject.put("thumbUrl", f0Var.f439399e);
                jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, f0Var.f439402h);
                jSONObject.put("videoUrl", f0Var.f439398d);
                yt2.j jVar = videoAlbumItem.f439380i;
                jSONObject.put("transInfo", jVar != null ? jVar.f439436e : null);
            }
            Intent intent = new Intent();
            yt2.k kVar = videoAlbumItem.f439377f;
            intent.putExtra("key_game_video_appid", kVar != null ? kVar.f439437d : null);
            yt2.k kVar2 = videoAlbumItem.f439377f;
            intent.putExtra("key_game_video_appname", kVar2 != null ? kVar2.f439438e : null);
            intent.putExtra("key_game_video_page_type", 2);
            yt2.j jVar2 = videoAlbumItem.f439380i;
            intent.putExtra("key_game_trans_info", jVar2 != null ? jVar2.f439436e : null);
            intent.putExtra("key_game_video_encode_json_array", true);
            lf0.e eVar = new lf0.e();
            eVar.q(jSONObject);
            intent.putExtra("key_video_info", eVar.toString());
            activity.setResult(-1, intent);
            activity.finish();
        }
        gameRecommendVideoFragment.N(true, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameRecommendVideoFragment$onViewCreated$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
