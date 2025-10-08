package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.n66;
import wq4.n71;
import wq4.o66;

/* loaded from: classes2.dex */
public final class rk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ il f117303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g4 f117304e;

    public rk(il ilVar, g4 g4Var) {
        this.f117303d = ilVar;
        this.f117304e = g4Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        n66 n66Var;
        LinkedList list;
        o66 o66Var;
        LinkedList list2;
        Object next;
        il ilVar = this.f117303d;
        n71 n71Var = (n71) ((oh5.n) ilVar.f116946p).getValue();
        if (n71Var == null || (list2 = n71Var.getList(0)) == null) {
            n66Var = null;
        } else {
            Iterator it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((n66) next).getInteger(0) == 3) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            n66Var = (n66) next;
        }
        int integer = (n66Var == null || (list = n66Var.getList(1)) == null || (o66Var = (o66) ph5.n0.X(list)) == null) ? 0 : o66Var.getInteger(1);
        AppCompatActivity activity = ilVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        int iF3 = ((FinderProfileAllLayoutUIC) d05.z.f207384a.a(activity).a(FinderProfileAllLayoutUIC.class)).F3(sf2.r1.class) * integer;
        int i16 = 0;
        for (sf2.j5 j5Var : ilVar.B3()) {
            i16 += ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getProfileTabScene() == 3) ? 1 : 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileUnlimitedFlowUIC", "[onAttachData] videoCount=" + i16 + " maxSize=" + iF3 + " rowCount=" + integer, null);
        if (i16 < iF3) {
            i75.c loadMoreFooter = ilVar.C3().getLoadMoreFooter();
            if (loadMoreFooter != null) {
                loadMoreFooter.a(true);
                return;
            }
            return;
        }
        RecyclerView recyclerView = ilVar.C3().getRecyclerView();
        if (recyclerView != null) {
            this.f117304e.G3(recyclerView, true, 10);
        }
        ilVar.getFeedLoader().requestRefresh();
    }
}
