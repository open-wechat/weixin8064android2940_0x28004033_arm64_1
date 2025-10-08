package q52;

import ah0.v;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.video.FinderVideoViewForTopic;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import d80.j2;
import e80.c1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import oe2.l4;
import oe2.n4;
import oe2.p4;
import q52.h;
import sf2.d3;
import wq4.bb2;
import wq4.q04;
import wq4.v72;

/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f333208a;

    /* renamed from: b, reason: collision with root package name */
    public FinderItem f333209b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.p f333210c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f333211d;

    /* renamed from: e, reason: collision with root package name */
    public r3 f333212e;

    /* renamed from: f, reason: collision with root package name */
    public ii3.q0 f333213f;

    /* renamed from: g, reason: collision with root package name */
    public String f333214g;

    /* renamed from: h, reason: collision with root package name */
    public FinderVideoViewForTopic f333215h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f333216i;

    /* renamed from: j, reason: collision with root package name */
    public final Runnable f333217j;

    /* renamed from: k, reason: collision with root package name */
    public final g f333218k;

    public h(AppCompatActivity activity, FinderItem finderItem, di5.p doPostCallback) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(doPostCallback, "doPostCallback");
        this.f333208a = activity;
        this.f333209b = finderItem;
        this.f333210c = doPostCallback;
        oh5.g gVar = c70.f119444a;
        this.f333216i = ((Number) ((o32.g) ((oh5.n) c70.f119455l).getValue()).p()).intValue() == 1;
        this.f333217j = new a(this);
        activity.getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.helper.FinderAudioExtractor$1
            @l0(m.ON_DESTROY)
            public final void onDestroy() {
                h hVar = this.f105584d;
                FinderVideoViewForTopic finderVideoViewForTopic = hVar.f333215h;
                if (finderVideoViewForTopic != null) {
                    finderVideoViewForTopic.stop();
                }
                hVar.f333215h = null;
                v.B(hVar.f333217j);
            }
        });
        this.f333218k = new g(this);
    }

    public final void a(String str, long j16) {
        m2.j("FinderAudioExtractor", "[extractOnThread] thread:" + Thread.currentThread().getName(), null);
        ah0.v.J(null, new d(this, str, j16));
    }

    public final String b() {
        String str = this.f333214g;
        if (str != null) {
            return str;
        }
        ii3.q0 q0Var = this.f333213f;
        String str2 = q0Var != null ? ((AudioCacheInfo) q0Var).f146500i : null;
        return str2 == null ? "" : str2;
    }

    public final boolean c(String str) {
        return up4.a.b(str) && up4.a.f(str) > 0;
    }

    public final void d(bb2 bb2Var) {
        FinderItem finderItem;
        p4 p4Var;
        FinderItem finderItem2 = this.f333209b;
        if (finderItem2 == null) {
            m2.e("FinderAudioExtractor", "preloadAudioFile: feed is null", null);
            return;
        }
        if (finderItem2.getMediaType() != 4) {
            if (bb2Var == null) {
                m2.e("FinderAudioExtractor", "preloadAudioFile: musicInfo is null", null);
                return;
            }
            String string = bb2Var.getString(5);
            if (string == null || string.length() == 0) {
                this.f333213f = null;
                this.f333211d = true;
                ah0.v.V(new f(this));
                m2.j("FinderAudioExtractor", "[downloadImgBgm] music url is null", null);
                return;
            }
            ((j2) ((c1) bv4.n0.c(c1.class))).getClass();
            AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
            audioCacheInfo.f146496e = (int) System.currentTimeMillis();
            audioCacheInfo.f146497f = bb2Var.getString(5);
            audioCacheInfo.f146500i = j9.f96800a.c(bb2Var);
            this.f333213f = audioCacheInfo;
            m2.j("FinderAudioExtractor", "[downloadImgBgm] musicUrl=" + audioCacheInfo.f146497f + " path=" + audioCacheInfo.f146500i + " downloadFinish=" + this.f333211d, null);
            ((j2) ((c1) bv4.n0.c(c1.class))).aa(this.f333208a, audioCacheInfo, new b(this, audioCacheInfo));
            return;
        }
        long id6 = finderItem2.getId();
        if (this.f333216i) {
            q04 q04Var = finderItem2.getMediaList().get(0);
            kotlin.jvm.internal.o.f(q04Var, "get(...)");
            q04 q04Var2 = q04Var;
            ArrayList arrayList = new ArrayList();
            LinkedList list = q04Var2.getList(15);
            kotlin.jvm.internal.o.f(list, "getSpec(...)");
            arrayList.addAll(list);
            if (arrayList.size() > 1) {
                ph5.g0.t(arrayList, new c());
            }
            StringBuilder sb6 = new StringBuilder("[downloadVideo] opt mediaSpecs:");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                v72 v72Var = (v72) it.next();
                arrayList2.add("[fileFormat:" + v72Var.getString(0) + " bitRate:" + v72Var.getInteger(2) + " audioBitrate:" + v72Var.getInteger(12) + ']');
                it = it;
                finderItem2 = finderItem2;
            }
            finderItem = finderItem2;
            sb6.append(arrayList2);
            m2.j("FinderAudioExtractor", sb6.toString(), null);
            String string2 = q04Var2.getString(9);
            if (string2 == null) {
                string2 = "";
            }
            for (d3 d3Var : dl2.w.f214876a.d(string2)) {
                if (d3Var.J0() && c(d3Var.D0())) {
                    m2.j("FinderAudioExtractor", "[downloadVideo] opt downloadFinish:" + this.f333211d + " originMediaId:" + string2 + " filePath:" + d3Var.D0() + " fileSize:" + up4.a.f(d3Var.D0()) + " feedId=" + ah0.v.t(id6), null);
                    a(d3Var.D0(), id6);
                    return;
                }
            }
            v72 v72Var2 = (v72) ph5.n0.X(arrayList);
            if (v72Var2 == null) {
                return;
            }
            f40 f40VarC = zi2.l.X.c(v72Var2.getString(0));
            p4Var = new p4(q04Var2, f40VarC, v72Var2.getString(0), 0, 0, null, false, null, 248, null);
            m2.j("FinderAudioExtractor", "[downloadVideo] opt mediaType:" + f40VarC + " fileFormat:" + v72Var2.getString(0) + " bitRate:" + v72Var2.getInteger(2) + " audioBitrate:" + v72Var2.getInteger(12) + " filePath:" + p4Var.getPath() + " url:" + p4Var.getUrl(), null);
        } else {
            finderItem = finderItem2;
            q04 q04Var3 = finderItem.getMediaList().get(0);
            kotlin.jvm.internal.o.f(q04Var3, "get(...)");
            p4 p4Var2 = new p4(q04Var3, f40.f119633t, "xV10", 0, 0, null, false, null, 248, null);
            String path = p4Var2.getPath();
            boolean zC = c(path);
            m2.j("FinderAudioExtractor", "[downloadVideo] isFileLegal:" + zC + ", mediaId:" + p4Var2.f319079e.getString(9) + " filePath:" + path + " fileSize:" + up4.a.f(path) + " feedId:" + ah0.v.t(id6), null);
            if (zC) {
                a(path, id6);
                return;
            }
            p4Var = p4Var2;
        }
        AppCompatActivity activity = this.f333208a;
        kotlin.jvm.internal.o.g(activity, "activity");
        int i16 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).f126830m;
        FinderVideoViewForTopic finderVideoViewForTopic = new FinderVideoViewForTopic(this.f333208a);
        this.f333215h = finderVideoViewForTopic;
        finderVideoViewForTopic.o0(p4Var, false, FeedData.Companion.b(finderItem));
        FinderVideoViewForTopic finderVideoViewForTopic2 = this.f333215h;
        if (finderVideoViewForTopic2 != null) {
            finderVideoViewForTopic2.setScaleType(k1.COVER);
        }
        FinderVideoViewForTopic finderVideoViewForTopic3 = this.f333215h;
        if (finderVideoViewForTopic3 != null) {
            n4 n4Var = new n4(i16, null, 2, null);
            g callback = this.f333218k;
            kotlin.jvm.internal.o.g(callback, "callback");
            finderVideoViewForTopic3.setIOnlineVideoProxy(new l4(n4Var, p4Var, callback));
        }
        FinderVideoViewForTopic finderVideoViewForTopic4 = this.f333215h;
        if (finderVideoViewForTopic4 != null) {
            finderVideoViewForTopic4.setIsShowBasicControls(false);
        }
        FinderVideoViewForTopic finderVideoViewForTopic5 = this.f333215h;
        if (finderVideoViewForTopic5 != null) {
            finderVideoViewForTopic5.setLoop(true);
        }
        FinderVideoViewForTopic finderVideoViewForTopic6 = this.f333215h;
        if (finderVideoViewForTopic6 != null) {
            finderVideoViewForTopic6.setMute(true);
        }
        FinderVideoViewForTopic finderVideoViewForTopic7 = this.f333215h;
        if (finderVideoViewForTopic7 != null) {
            finderVideoViewForTopic7.p0();
        }
    }

    public final boolean e(Context context) {
        r3 r3Var;
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f333211d) {
            return false;
        }
        r3 r3Var2 = this.f333212e;
        if (r3Var2 == null) {
            this.f333212e = r3.g(context, context.getString(R.string.cxo), true, 2, null);
        } else {
            if ((r3Var2.isShowing() ? false : true) && (r3Var = this.f333212e) != null) {
                r3Var.show();
            }
        }
        ah0.v.B(this.f333217j);
        ah0.v.U(((Number) ((o32.g) ((oh5.n) a20.f119080j6).getValue()).p()).longValue() * 1000, this.f333217j);
        return true;
    }
}
