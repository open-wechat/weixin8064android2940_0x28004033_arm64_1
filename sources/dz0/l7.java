package dz0;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;
import pp2.eb;

/* loaded from: classes3.dex */
public final class l7 implements ta {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x05ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:589:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x06af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:626:0x06b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:628:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:679:? A[RETURN, SYNTHETIC] */
    @Override // dz0.ta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.View r48, androidx.appcompat.app.AppCompatActivity r49, pp2.eb r50, up2.a r51, di5.p r52) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2169
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.l7.a(android.view.View, androidx.appcompat.app.AppCompatActivity, pp2.eb, up2.a, di5.p):void");
    }

    @Override // dz0.ta
    public void b(View clickedRootView, AppCompatActivity contextActivity, BaseFinderFeed feed, up2.a scene, di5.p onAnimationEndCallback) throws JSONException {
        kotlin.jvm.internal.o.g(clickedRootView, "clickedRootView");
        kotlin.jvm.internal.o.g(contextActivity, "contextActivity");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(onAnimationEndCallback, "onAnimationEndCallback");
        a(clickedRootView, contextActivity, new eb(feed.getFeedObject().getUserName(), feed.getFeedObject().getId(), feed.getFeedObject().getObjectNonceId(), feed.getFeedObject().getLiveInfo(), feed.c0(), feed.getFeedObject().getNickName(), null, null, 192, null), scene, onAnimationEndCallback);
    }
}
