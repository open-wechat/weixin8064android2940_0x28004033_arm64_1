package com.tencent.mm.plugin.mv.ui.open.text_status;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ca3.t;
import cb3.d;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.adapter.MusicLyricLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import da3.h1;
import gb3.f;
import gb3.i;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0014\u0010\u0015B\u0019\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u0014\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/open/text_status/TingMusicLyricsView;", "Landroid/widget/RelativeLayout;", "", "lyric", "Loh5/f0;", "setupLyricContent", "", "currentPos", "setupCurrentTime", "Lgb3/i;", "d", "Loh5/g;", "getLyricManager", "()Lgb3/i;", "lyricManager", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingMusicLyricsView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g lyricManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TingMusicLyricsView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.d0h, this);
        this.lyricManager = h.a(new f(context, this));
    }

    private final i getLyricManager() {
        return (i) ((n) this.lyricManager).getValue();
    }

    public final void a() {
        i lyricManager = getLyricManager();
        lyricManager.getClass();
        m2.j("MicroMsg.Ting.TingMusicLyricsViewManager", "onCreate" + t.g().a(), null);
        lyricManager.a().setLayoutManager(new MusicLyricLayoutManager(lyricManager.f237149a, 0, false, 6, null));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lyricManager.a().getLayoutParams();
        if (marginLayoutParams == null) {
            return;
        }
        Context context = lyricManager.f237149a;
        marginLayoutParams.topMargin = (int) ((context.getResources().getDisplayMetrics().heightPixels * 0.37f) - a.b(context, 15));
    }

    public final void b() {
        i lyricManager = getLyricManager();
        lyricManager.f237152d.clear();
        lyricManager.f237153e = null;
    }

    public final void setupCurrentTime(int i16) {
        LinearLayoutManager linearLayoutManager;
        i lyricManager = getLyricManager();
        int iA = lyricManager.f237154f;
        h1 h1Var = lyricManager.f237153e;
        if (h1Var != null) {
            iA = h1Var.a(i16);
        }
        if (iA != lyricManager.f237154f && iA >= 0 && (linearLayoutManager = (LinearLayoutManager) lyricManager.a().getLayoutManager()) != null) {
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            lyricManager.a().e1();
            if (iA <= iY + 1 && iW - 1 <= iA) {
                RecyclerView recyclerViewA = lyricManager.a();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Integer.valueOf(iA));
                Collections.reverse(arrayList);
                ie0.a.d(recyclerViewA, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/open/text_status/TingMusicLyricsViewManager", "setCurrentTime", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                recyclerViewA.b1(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerViewA, "com/tencent/mm/plugin/mv/ui/open/text_status/TingMusicLyricsViewManager", "setCurrentTime", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            } else {
                RecyclerView recyclerViewA2 = lyricManager.a();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(Integer.valueOf(iA));
                Collections.reverse(arrayList2);
                ie0.a.d(recyclerViewA2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/open/text_status/TingMusicLyricsViewManager", "setCurrentTime", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerViewA2.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(recyclerViewA2, "com/tencent/mm/plugin/mv/ui/open/text_status/TingMusicLyricsViewManager", "setCurrentTime", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        lyricManager.f237154f = iA;
    }

    public final void setupLyricContent(String lyric) {
        o.g(lyric, "lyric");
        i lyricManager = getLyricManager();
        lyricManager.getClass();
        if (!(lyric.length() > 0)) {
            lyric = null;
        }
        if (lyric != null) {
            ArrayList arrayList = lyricManager.f237152d;
            arrayList.clear();
            h1 h1VarF = h1.f(lyric, "", "", true, "", false, false);
            if (h1VarF.e() <= 1) {
                h1VarF = null;
            }
            lyricManager.f237153e = h1VarF;
            if (h1VarF != null) {
                int iE = h1VarF.e();
                for (int i16 = 0; i16 < iE; i16++) {
                    String str = h1VarF.d(i16).f209457b;
                    if (str == null) {
                        str = "";
                    }
                    arrayList.add(str);
                }
            }
            if (((d) lyricManager.a().getAdapter()) == null) {
                RecyclerView recyclerViewA = lyricManager.a();
                d dVar = new d(lyricManager.f237155g);
                dVar.v(arrayList);
                recyclerViewA.setAdapter(dVar);
            }
            m2.j("MicroMsg.Ting.TingMusicLyricsViewManager", "setSongInfo, lyric.length:" + lyric.length() + ", lyricLine.size:" + arrayList.size() + ", lyricRv-Visisble:" + lyricManager.a().getVisibility() + ", lyricRv.alpha:" + lyricManager.a().getAlpha(), null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TingMusicLyricsView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TingMusicLyricsView(Context context) {
        this(context, null, 0);
        o.g(context, "context");
    }
}
