package j42;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.music.fragment.FinderMusicTopicFragment;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import wq4.bb2;
import wq4.jb2;

/* loaded from: classes2.dex */
public abstract class f0 {
    public static final String a(jb2 jb2Var, Activity activity) {
        String avatarUrl;
        bb2 bb2Var;
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean z16 = jb2Var != null && jb2Var.getInteger(14) == 1;
        boolean z17 = jb2Var != null && jb2Var.getInteger(13) == 0;
        FinderItem finderItemH = cl2.k.f24702a.h(b(activity));
        if ((z16 || !z17) && finderItemH != null ? (avatarUrl = finderItemH.getAvatarUrl()) == null : !(jb2Var != null && (bb2Var = (bb2) jb2Var.getCustom(3)) != null && (avatarUrl = bb2Var.getString(1)) != null)) {
            avatarUrl = "";
        }
        StringBuilder sb6 = new StringBuilder("[getMusicCoverUrl] isAudio:");
        sb6.append(z16);
        sb6.append(" hasCopyright:");
        sb6.append(z17);
        sb6.append(" feed:");
        sb6.append(finderItemH != null);
        sb6.append(" coverUrl:");
        sb6.append(avatarUrl);
        m2.j("FinderMusicExt", sb6.toString(), null);
        return avatarUrl;
    }

    public static final long b(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        Intent intent = activity.getIntent();
        long longExtra = intent != null ? intent.getLongExtra("key_feed_id", 0L) : 0L;
        if (longExtra != 0 && cl2.k.f24702a.h(longExtra) != null) {
            return longExtra;
        }
        d05.z zVar = d05.z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i22.k0 k0Var = (i22.k0) zVar.a((AppCompatActivity) activity).e(i22.k0.class);
        if (k0Var == null) {
            return 0L;
        }
        FinderMusicTopicFragment finderMusicTopicFragment = k0Var.I;
        BaseFinderFeed baseFinderFeed = null;
        if (finderMusicTopicFragment != null) {
            FinderTopicFeedLoader finderTopicFeedLoader = ((i22.j0) zVar.b(finderMusicTopicFragment).a(i22.j0.class)).f96477r;
            if (finderTopicFeedLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            List<E> listOfType = finderTopicFeedLoader.getListOfType(BaseFinderFeed.class);
            if (listOfType != 0) {
                baseFinderFeed = (BaseFinderFeed) ph5.n0.X(listOfType);
            }
        }
        if (baseFinderFeed != null) {
            return baseFinderFeed.getItemId();
        }
        return 0L;
    }

    public static final String c(jb2 jb2Var, Activity activity, FinderItem finderItem) {
        String nickName;
        bb2 bb2Var;
        String string;
        kotlin.jvm.internal.o.g(activity, "activity");
        if (finderItem == null) {
            finderItem = cl2.k.f24702a.h(b(activity));
        }
        String string2 = "";
        if (finderItem == null || (nickName = finderItem.getNickName()) == null) {
            nickName = "";
        }
        int i16 = 0;
        boolean z16 = jb2Var != null && jb2Var.getInteger(14) == 1;
        boolean z17 = jb2Var != null && jb2Var.getInteger(13) == 0;
        if ((nickName.length() > 0) && (z16 || !z17)) {
            i16 = R.string.low;
        }
        if (i16 != 0) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String string3 = activity.getResources().getString(i16, nickName);
            ((w90.e) xVar).getClass();
            string2 = com.tencent.mm.pluginsdk.ui.span.a0.i(activity, string3).toString();
        } else if (jb2Var != null && (bb2Var = (bb2) jb2Var.getCustom(3)) != null && (string = bb2Var.getString(2)) != null) {
            string2 = string;
        }
        kotlin.jvm.internal.o.d(string2);
        m2.j("FinderMusicExt", "[getMusicTopicName] isAudio:" + z16 + " hasCopyRight:" + z17 + " nickName:" + nickName + " topicName:" + string2, null);
        return string2;
    }
}
