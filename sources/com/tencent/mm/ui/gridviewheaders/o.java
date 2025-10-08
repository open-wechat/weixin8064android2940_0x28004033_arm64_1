package com.tencent.mm.ui.gridviewheaders;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import ko1.a3;
import ko1.w2;
import ko1.w2$$a;

/* loaded from: classes10.dex */
public class o extends q implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public int f195602f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ GridHeadersGridView f195603g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(GridHeadersGridView gridHeadersGridView, i iVar) {
        super(gridHeadersGridView, null);
        this.f195603g = gridHeadersGridView;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        View viewD;
        HashSet hashSet;
        GridHeadersGridView gridHeadersGridView = this.f195603g;
        gridHeadersGridView.getClass();
        h hVar = gridHeadersGridView.H;
        if (hVar == null || hVar.getCount() <= 0 || (i16 = this.f195602f) == -1 || i16 >= gridHeadersGridView.H.getCount()) {
            return;
        }
        GridHeadersGridView gridHeadersGridView2 = this.f195605e;
        boolean z16 = true;
        if (!(gridHeadersGridView2.hasWindowFocus() && gridHeadersGridView2.getWindowAttachCount() == this.f195604d) || (viewD = gridHeadersGridView.d(this.f195602f)) == null) {
            return;
        }
        int i17 = this.f195602f;
        if (i17 != -2) {
            gridHeadersGridView.H.a(gridHeadersGridView.getFirstVisiblePosition() + i17);
        }
        if (gridHeadersGridView.f195570w != null) {
            gridHeadersGridView.playSoundEffect(0);
            viewD.sendAccessibilityEvent(1);
            w2 w2Var = ((w2$$a) gridHeadersGridView.f195570w).f292524a;
            w2Var.getClass();
            a3 a3Var = (a3) viewD.getTag();
            int i18 = a3Var.f291829a;
            ArrayList arrayList = w2Var.f292513f;
            long jB = ((jo1.l) arrayList.get(i18)).b();
            m2.j("MicroMsg.CleanChattingDetailAdapter", "select header position=%d | headerId=%d", Integer.valueOf(a3Var.f291829a), Long.valueOf(jB));
            HashSet hashSet2 = new HashSet();
            for (int i19 = 0; i19 < arrayList.size(); i19++) {
                if (((jo1.l) arrayList.get(i19)).b() == jB) {
                    hashSet2.add(Integer.valueOf(i19));
                }
            }
            Iterator it = hashSet2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                hashSet = w2Var.f292511d;
                if (!zHasNext) {
                    break;
                } else if (!hashSet.remove(Integer.valueOf(((Integer) it.next()).intValue()))) {
                    z16 = false;
                }
            }
            if (!z16) {
                hashSet.addAll(hashSet2);
            }
            w2Var.c();
            w2Var.notifyDataSetChanged();
        }
    }
}
