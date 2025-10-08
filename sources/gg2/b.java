package gg2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import fg2.f;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import md2.j4;
import oh5.g;
import oh5.n;
import ph5.n0;
import sf2.f1;
import sf2.j5;
import ug2.d;
import x52.nl;

/* loaded from: classes9.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final List f246878a;

    /* renamed from: b, reason: collision with root package name */
    public final WxRecyclerAdapter f246879b;

    /* renamed from: c, reason: collision with root package name */
    public final int f246880c;

    /* renamed from: d, reason: collision with root package name */
    public final int f246881d;

    /* renamed from: e, reason: collision with root package name */
    public final int f246882e;

    /* renamed from: f, reason: collision with root package name */
    public int f246883f;

    public b(List feedList, WxRecyclerAdapter wxRecyclerAdapter, int i16) {
        o.g(feedList, "feedList");
        this.f246878a = feedList;
        this.f246879b = wxRecyclerAdapter;
        this.f246880c = i16;
        m2.j("NearbyLiveAutoPlaySelector", "create NearbyLiveAutoPlaySelector focusItemCount: " + i16, null);
        this.f246881d = a3.f181960a.getResources().getDisplayMetrics().heightPixels;
        this.f246882e = a3.f181960a.getResources().getDisplayMetrics().widthPixels;
        this.f246883f = 1;
    }

    @Override // gg2.a
    public void a(int i16) {
        this.f246883f = i16;
        m2.j("NearbyLiveAutoPlaySelector", "setFocusPlayMode: " + this.f246883f, null);
        if (j4.f304079a.E()) {
            nl nlVar = nl.f420402a;
            g gVar = nl.f420562u;
            if (((Number) ((o32.g) ((n) gVar).getValue()).p()).intValue() != -1) {
                this.f246883f = ((Number) ((o32.g) ((n) gVar).getValue()).p()).intValue();
                m2.j("NearbyLiveAutoPlaySelector", "setFocusPlayModeFromMock: " + this.f246883f, null);
            }
        }
    }

    @Override // gg2.a
    public Set b(StaggeredGridLayoutManager layoutManager, HashSet curLivePreviewDataSet) {
        o.g(layoutManager, "layoutManager");
        o.g(curLivePreviewDataSet, "curLivePreviewDataSet");
        boolean z16 = curLivePreviewDataSet.size() == 1 && f(layoutManager, ((f) n0.U(curLivePreviewDataSet)).f229054a);
        if (curLivePreviewDataSet.size() < this.f246880c && !z16) {
            return new HashSet();
        }
        m2.j("NearbyLiveAutoPlaySelector", "findAutoStopItem isSingleOneLine:" + z16, null);
        return curLivePreviewDataSet;
    }

    @Override // gg2.a
    public int[] c(StaggeredGridLayoutManager layoutManager, int[] firstVisibleItemPos, int[] lastVisibleItemPos) {
        o.g(layoutManager, "layoutManager");
        o.g(firstVisibleItemPos, "firstVisibleItemPos");
        o.g(lastVisibleItemPos, "lastVisibleItemPos");
        return ((Number) ((o32.g) ((n) nl.T0).getValue()).p()).intValue() == 1 ? d(layoutManager, firstVisibleItemPos, lastVisibleItemPos) : d(layoutManager, firstVisibleItemPos, lastVisibleItemPos);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ff A[LOOP:0: B:7:0x003c->B:28:0x00ff, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0239 A[LOOP:1: B:32:0x0115->B:57:0x0239, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0240 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int[] d(androidx.recyclerview.widget.StaggeredGridLayoutManager r17, int[] r18, int[] r19) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gg2.b.d(androidx.recyclerview.widget.StaggeredGridLayoutManager, int[], int[]):int[]");
    }

    public j5 e(int i16) {
        List list = this.f246878a;
        if (list == null) {
            m2.s("NearbyLiveAutoPlaySelector", "getFeedByPos return for feedList:" + list, null);
            return null;
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.f246879b;
        int iX = i16 - (wxRecyclerAdapter != null ? wxRecyclerAdapter.X() : 0);
        if (iX < 0 || iX >= list.size()) {
            m2.s("NearbyLiveAutoPlaySelector", "getFeedByPos return for invalid pos:" + i16, null);
            return null;
        }
        Object obj = list.get(iX);
        if (obj instanceof j5) {
            return (j5) obj;
        }
        return null;
    }

    public boolean f(StaggeredGridLayoutManager layoutManager, int i16) {
        o.g(layoutManager, "layoutManager");
        if (e(i16) instanceof d) {
            return true;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(i16);
        if (viewFindViewByPosition != null) {
            Rect rect = new Rect();
            viewFindViewByPosition.getGlobalVisibleRect(rect);
            int i17 = rect.right;
            int i18 = this.f246882e;
            boolean z16 = i17 < i18 / 2;
            boolean z17 = rect.left > i18 / 2;
            m2.j("NearbyLiveAutoPlaySelector", "isSingleOneLine pos: " + i16 + " left: " + rect.left + " right: " + rect.right, null);
            if (z16) {
                return !(e(i16 + 1) instanceof f1);
            }
            if (z17) {
                return !(e(i16 - 1) instanceof f1);
            }
        }
        return false;
    }
}
