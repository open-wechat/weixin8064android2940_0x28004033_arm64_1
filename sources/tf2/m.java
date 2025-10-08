package tf2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import ii3.q0;
import tw4.t4;
import wq4.bb2;
import wq4.sr2;

/* loaded from: classes2.dex */
public final class m implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderFollowTopicHeaderView f364223d;

    /* renamed from: e */
    public final /* synthetic */ String f364224e;

    public m(FinderFollowTopicHeaderView finderFollowTopicHeaderView, String str) {
        this.f364223d = finderFollowTopicHeaderView;
        this.f364224e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        String str;
        String audioPath;
        String string;
        String str2;
        bb2 bb2Var;
        bb2 bb2Var2;
        String string2;
        FinderContact finderContact;
        int i17;
        bb2 bb2Var3;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderObject feedObject;
        Intent intent = new Intent();
        int itemId = menuItem.getItemId();
        if (itemId == 1001) {
            intent.putExtra("key_finder_post_router", 2);
        } else if (itemId == 1002) {
            intent.putExtra("key_finder_post_router", 3);
        }
        FinderFollowTopicHeaderView finderFollowTopicHeaderView = this.f364223d;
        str = "";
        if (finderFollowTopicHeaderView.getType() == 1) {
            audioPath = finderFollowTopicHeaderView.getAudioPath();
            sr2 finderBgmInfo = finderFollowTopicHeaderView.getFinderBgmInfo();
            String string3 = finderBgmInfo != null ? finderBgmInfo.getString(3) : null;
            str2 = string3 != null ? string3 : "-1";
            sr2 finderBgmInfo2 = finderFollowTopicHeaderView.getFinderBgmInfo();
            string = finderBgmInfo2 != null ? finderBgmInfo2.getString(2) : null;
            if (string == null) {
                string = "";
            }
            FinderItem originFeed = finderFollowTopicHeaderView.getOriginFeed();
            intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PLAY_DURATION", (originFeed == null || (feedObject = originFeed.getFeedObject()) == null) ? 0 : (int) cl2.z.b(feedObject));
            FinderItem originFeed2 = finderFollowTopicHeaderView.getOriginFeed();
            intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_COVER_URL", originFeed2 != null ? originFeed2.getAvatarUrl() : null);
            if (((js0.m0) ((zj0.h0) n0.c(zj0.h0.class))).Ca(false)) {
                FinderItem originFeed3 = finderFollowTopicHeaderView.getOriginFeed();
                String strConcat = "wxfinderobject_".concat(ah0.v.t(originFeed3 != null ? originFeed3.getId() : 0L));
                bb2Var = new bb2();
                bb2Var.set(12, "");
                FinderItem originFeed4 = finderFollowTopicHeaderView.getOriginFeed();
                bb2Var.set(1, originFeed4 != null ? originFeed4.getAvatarUrl() : null);
                Resources resources = finderFollowTopicHeaderView.getContext().getResources();
                Object[] objArr = new Object[1];
                sr2 finderBgmInfo3 = finderFollowTopicHeaderView.getFinderBgmInfo();
                objArr[0] = (finderBgmInfo3 == null || (finderContact3 = (FinderContact) finderBgmInfo3.getCustom(0)) == null) ? null : finderContact3.getNickname();
                bb2Var.set(2, resources.getString(R.string.cxs, objArr));
                intent.putExtra("KEY_FINDER_POST_MUSIC_FEEDID", strConcat);
                str = str2;
            } else {
                str = str2;
                bb2Var = null;
            }
        } else if (finderFollowTopicHeaderView.getType() == 2) {
            q0 audioInfo = finderFollowTopicHeaderView.getAudioInfo();
            if (audioInfo == null || (audioPath = ((AudioCacheInfo) audioInfo).f146500i) == null) {
                audioPath = "";
            }
            sr2 finderBgmInfo4 = finderFollowTopicHeaderView.getFinderBgmInfo();
            String string4 = finderBgmInfo4 != null ? finderBgmInfo4.getString(3) : null;
            str2 = string4 != null ? string4 : "-1";
            sr2 finderBgmInfo5 = finderFollowTopicHeaderView.getFinderBgmInfo();
            if (finderBgmInfo5 == null || (bb2Var2 = (bb2) finderBgmInfo5.getCustom(1)) == null) {
                string = "";
                bb2Var = null;
            } else {
                string = bb2Var2.getString(5);
                if (string == null) {
                    string = "";
                }
                bb2Var = new bb2();
                sr2 finderBgmInfo6 = finderFollowTopicHeaderView.getFinderBgmInfo();
                if (finderBgmInfo6 == null || (string2 = finderBgmInfo6.getString(3)) == null) {
                    string2 = "";
                }
                bb2Var.set(0, string2);
                String string5 = bb2Var2.getString(5);
                bb2Var.set(5, string5 != null ? string5 : "");
                bb2Var.set(3, bb2Var2.getString(3));
                bb2Var.set(2, bb2Var2.getString(2));
            }
            str = str2;
        } else {
            audioPath = "";
            string = audioPath;
            bb2Var = null;
        }
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_ID", str);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PATH", audioPath);
        intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO", bb2Var != null ? bb2Var.toByteArray() : null);
        sr2 finderBgmInfo7 = finderFollowTopicHeaderView.getFinderBgmInfo();
        String username = (finderBgmInfo7 == null || (finderContact2 = (FinderContact) finderBgmInfo7.getCustom(0)) == null) ? null : finderContact2.getUsername();
        Context context = finderFollowTopicHeaderView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        intent.putExtra("KEY_FINDER_POST_BGM_IF_ORIGIN", kotlin.jvm.internal.o.b(username, np2.c.e(context)));
        intent.putExtra("KEY_FINDER_POST_ORIGIN_BGM_URL", string);
        sr2 finderBgmInfo8 = finderFollowTopicHeaderView.getFinderBgmInfo();
        if ((finderBgmInfo8 != null ? (bb2) finderBgmInfo8.getCustom(1) : null) != null) {
            sr2 finderBgmInfo9 = finderFollowTopicHeaderView.getFinderBgmInfo();
            intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_NAME", String.valueOf((finderBgmInfo9 == null || (bb2Var3 = (bb2) finderBgmInfo9.getCustom(1)) == null) ? null : bb2Var3.getString(2)));
        } else {
            Resources resources2 = finderFollowTopicHeaderView.getContext().getResources();
            Object[] objArr2 = new Object[1];
            sr2 finderBgmInfo10 = finderFollowTopicHeaderView.getFinderBgmInfo();
            objArr2[0] = (finderBgmInfo10 == null || (finderContact = (FinderContact) finderBgmInfo10.getCustom(0)) == null) ? null : finderContact.getNickname();
            String string6 = resources2.getString(R.string.cxs, objArr2);
            kotlin.jvm.internal.o.f(string6, "getString(...)");
            intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_NAME", string6);
        }
        m2.j("FinderFollowTopicHeaderView", "tabType " + finderFollowTopicHeaderView.getTabType(), null);
        int tabType = finderFollowTopicHeaderView.getTabType();
        if (tabType == 1 || tabType == 35 || tabType == 3 || tabType == 4) {
            i17 = 5;
        } else {
            i17 = 5;
            if (tabType == 5 || tabType == 6) {
                i17 = 7;
            }
        }
        intent.putExtra("key_finder_post_from", i17);
        intent.putExtra("key_finder_post_id", this.f364224e);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context2 = finderFollowTopicHeaderView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        j0Var.ae(context2, intent);
    }
}
