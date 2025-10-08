package tf2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class v extends UIComponent {

    /* renamed from: d */
    public final HashMap f364236d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f364236d = new HashMap();
    }

    public final void B3() {
        HashMap map = this.f364236d;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((uf2.h) ((Map.Entry) it.next()).getValue()).release();
        }
        map.clear();
    }

    public final void C3(FinderImgFeedMusicTag view) {
        kotlin.jvm.internal.o.g(view, "view");
        HashMap map = this.f364236d;
        uf2.h hVar = (uf2.h) map.get(view);
        if (hVar != null) {
            hVar.release();
        }
        map.remove(view);
        m2.j("FinderImgFeedMusicPlayer", view.getId() + " dettach, player size:" + map.size(), null);
    }

    public final FinderImageBanner D3(View view) {
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        View viewFindViewById = viewGroup != null ? viewGroup.findViewById(R.id.fs3) : null;
        if (viewFindViewById instanceof FinderImageBanner) {
            return (FinderImageBanner) viewFindViewById;
        }
        return null;
    }

    public final void E3(di5.l lVar) {
        uf2.h hVar;
        for (Map.Entry entry : this.f364236d.entrySet()) {
            if (!(lVar != null ? ((Boolean) lVar.invoke(entry.getKey())).booleanValue() : false)) {
                FinderImageBanner finderImageBannerD3 = D3((View) entry.getKey());
                if (finderImageBannerD3 != null) {
                    finderImageBannerD3.l();
                }
                FinderImgFeedMusicTag finderImgFeedMusicTag = (FinderImgFeedMusicTag) entry.getKey();
                if (finderImgFeedMusicTag.musicInfo == null || (hVar = finderImgFeedMusicTag.player) == null) {
                    m2.j("FinderImgFeedMusicTag", "[pauseMusicAuto] musicInfo = " + finderImgFeedMusicTag.musicInfo + ",player = " + finderImgFeedMusicTag.player, null);
                } else if (!hVar.isPlaying()) {
                    m2.j("FinderImgFeedMusicTag", "[pauseMusicAuto] music paused", null);
                } else {
                    finderImgFeedMusicTag.isMusicFocused = false;
                    finderImgFeedMusicTag.shouldMusicResume = false;
                    finderImgFeedMusicTag.isMusicPauseManually = false;
                    if (finderImgFeedMusicTag.musicInfo != null) {
                        uf2.h hVar2 = finderImgFeedMusicTag.player;
                        if (hVar2 != null) {
                            hVar2.pause();
                        }
                        finderImgFeedMusicTag.f();
                        finderImgFeedMusicTag.onPlayCallback.invoke(Boolean.FALSE);
                    }
                }
            }
        }
    }

    public final void F3() {
        for (Map.Entry entry : this.f364236d.entrySet()) {
            if (((FinderImgFeedMusicTag) entry.getKey()).isMusicFocused) {
                ((FinderImgFeedMusicTag) entry.getKey()).setShouldMusicResume(((uf2.h) entry.getValue()).isPlaying());
                ((FinderImgFeedMusicTag) entry.getKey()).d(false);
                FinderImageBanner finderImageBannerD3 = D3((View) entry.getKey());
                if (finderImageBannerD3 != null) {
                    finderImageBannerD3.l();
                }
            }
        }
    }

    public final void G3() {
        for (Map.Entry entry : this.f364236d.entrySet()) {
            if (((FinderImgFeedMusicTag) entry.getKey()).isMusicFocused && ((FinderImgFeedMusicTag) entry.getKey()).getShouldMusicResume()) {
                ((uf2.h) entry.getValue()).play();
                FinderImageBanner finderImageBannerD3 = D3((View) entry.getKey());
                if (finderImageBannerD3 != null) {
                    finderImageBannerD3.k();
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f364236d = new HashMap();
    }
}
