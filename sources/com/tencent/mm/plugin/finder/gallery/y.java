package com.tencent.mm.plugin.finder.gallery;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicPostSelectEvent;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import dl.jk;
import org.json.JSONException;
import sf2.j5;
import tw4.u7;
import wq4.q04;

/* loaded from: classes2.dex */
public final class y extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a data) {
        super(data);
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public c75.s a(int i16) {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.gallery.FinderGalleryMusicPostConfig$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 2 || type == 4 || type == 9) {
                    return new w(this.this$0);
                }
                j42.k.a("FinderStaggeredConfig", type);
                return new l2();
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public boolean b() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public void c(AppCompatActivity activity, BaseFeedLoader feedLoader, int i16, int i17) throws JSONException {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        j5 j5Var = (j5) feedLoader.getDataListJustForAdapter().get(i16);
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        if (baseFinderFeed != null) {
            m2.j("FinderGalleryMusicPostConfig", "enterGalleryTimelinePage: itemType=" + baseFinderFeed.h() + ", fixPos=" + i16 + ", tabType=" + i17, null);
            if (baseFinderFeed.h() == 4) {
                q04 q04Var = (q04) ph5.n0.X(baseFinderFeed.getFeedObject().getMediaList());
                long j16 = q04Var != null ? q04Var.getLong(24) : 0L;
                StringBuilder sb6 = new StringBuilder("enterGalleryTimelinePage: videoDurationMs=");
                sb6.append(j16);
                sb6.append(", miniDurationMs=");
                a aVar = this.f105526a;
                sb6.append(aVar.f105512e);
                sb6.append(", maxDurationMs=");
                sb6.append(aVar.f105513f);
                m2.j("FinderGalleryMusicPostConfig", sb6.toString(), null);
                long j17 = aVar.f105512e;
                if (j17 <= 0 || j16 >= j17) {
                    long j18 = aVar.f105513f;
                    if (j18 <= 0 || j16 <= j18) {
                        Intent intent = new Intent();
                        BaseFeedLoader.saveCache$default(feedLoader, intent, i16, null, 4, null);
                        long j19 = 1000;
                        intent.putExtra("MINI_DURATION", (int) (aVar.f105512e / j19));
                        intent.putExtra("MAX_DURATION", (int) (aVar.f105513f / j19));
                        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).cf(activity, intent, 10005, aVar.f105509b, aVar.f105510c, i17);
                    } else {
                        u7.makeText(activity, activity.getResources().getString(R.string.lk2, Long.valueOf(aVar.f105513f / 1000)), 0).show();
                    }
                } else {
                    u7.makeText(activity, activity.getResources().getString(R.string.eq6, Long.valueOf(aVar.f105512e / 1000)), 0).show();
                }
            } else {
                u7.makeText(activity, R.string.eq8, 0).show();
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("FinderGalleryMusicPostConfig", "enterGalleryTimelinePage: error, feed=" + j5Var + ", fixPos=" + i16 + ", tabType=" + i17, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public androidx.recyclerview.widget.m2 e(int i16) {
        return new x();
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public RecyclerView.LayoutManager f(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 3);
        gridLayoutManager.setItemPrefetchEnabled(true);
        return gridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public int g() {
        return 10005;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0070  */
    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(com.tencent.mm.ui.MMActivity r4, int r5, int r6, android.content.Intent r7, com.tencent.mm.plugin.finder.gallery.c r8) {
        /*
            r3 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "curActivity"
            kotlin.jvm.internal.o.g(r8, r0)
            r8 = 0
            if (r7 == 0) goto L14
            java.lang.String r0 = "SELECT_OBJECT"
            byte[] r7 = r7.getByteArrayExtra(r0)
            goto L15
        L14:
            r7 = r8
        L15:
            if (r7 == 0) goto L1f
            com.tencent.mm.protocal.protobuf.FinderObject r8 = new com.tencent.mm.protocal.protobuf.FinderObject
            r8.<init>()
            r8.parseFrom(r7)
        L1f:
            com.tencent.mm.plugin.finder.gallery.b0 r7 = com.tencent.mm.plugin.finder.gallery.b0.f105516a
            r0 = 10005(0x2715, float:1.402E-41)
            if (r5 != r0) goto L89
            r1 = -1
            if (r6 != r1) goto L89
            if (r8 == 0) goto L89
            com.tencent.mm.plugin.finder.storage.o30 r5 = com.tencent.mm.plugin.finder.storage.FinderItem.Companion
            r6 = 0
            com.tencent.mm.plugin.finder.storage.FinderItem r5 = r5.a(r8, r6)
            java.util.LinkedList r5 = r5.getMediaList()
            java.lang.Object r5 = ph5.n0.X(r5)
            wq4.q04 r5 = (wq4.q04) r5
            if (r5 == 0) goto L5e
            r0 = 3
            int r0 = r5.getInteger(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.getString(r6)
            r1.append(r2)
            r2 = 18
            java.lang.String r5 = r5.getString(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            if (r5 != 0) goto L61
            goto L5f
        L5e:
            r0 = r6
        L5f:
            java.lang.String r5 = ""
        L61:
            com.tencent.mm.autogen.events.MusicPostSelectEvent r1 = new com.tencent.mm.autogen.events.MusicPostSelectEvent
            r1.<init>()
            dl.jk r2 = r1.f51858g
            r2.f213282a = r5
            int r5 = r5.length()
            if (r5 != 0) goto L71
            r6 = 1
        L71:
            r2.f213284c = r6
            r2.f213286e = r0
            long r5 = r8.getId()
            r2.f213283b = r5
            r1.e()
            r4.finish()
            long r4 = r8.getId()
            r7.c(r4)
            goto L97
        L89:
            if (r5 != r0) goto L97
            if (r8 == 0) goto L92
            long r4 = r8.getId()
            goto L94
        L92:
            r4 = 0
        L94:
            r7.e(r4)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.gallery.y.h(com.tencent.mm.ui.MMActivity, int, int, android.content.Intent, com.tencent.mm.plugin.finder.gallery.c):void");
    }

    @Override // com.tencent.mm.plugin.finder.gallery.m, com.tencent.mm.plugin.finder.gallery.d
    public void j() {
        MusicPostSelectEvent musicPostSelectEvent = new MusicPostSelectEvent();
        jk jkVar = musicPostSelectEvent.f51858g;
        jkVar.f213282a = "";
        jkVar.f213284c = true;
        musicPostSelectEvent.e();
    }
}
