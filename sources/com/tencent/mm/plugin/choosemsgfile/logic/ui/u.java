package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.plugin.choosemsgfile.ui.f0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import dl.ie;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes13.dex */
public class u extends b {

    /* renamed from: d, reason: collision with root package name */
    public c f90180d;

    /* renamed from: e, reason: collision with root package name */
    public final IListener f90181e;

    /* renamed from: f, reason: collision with root package name */
    public GridLayoutManager f90182f;

    /* renamed from: g, reason: collision with root package name */
    public int f90183g;

    /* renamed from: h, reason: collision with root package name */
    public int f90184h;

    public u(f0 f0Var) {
        super(f0Var);
        this.f90183g = 0;
        this.f90184h = 0;
        final b0 b0Var = b0.f50648d;
        this.f90181e = new IListener<GalleryPhotoInfoEvent>(b0Var) { // from class: com.tencent.mm.plugin.choosemsgfile.logic.ui.ChooseMsgFileUIController$1
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                View childAt;
                GalleryPhotoInfoEvent galleryPhotoInfoEvent = (GalleryPhotoInfoEvent) iEvent;
                long j16 = galleryPhotoInfoEvent.f51700g.f213028c;
                u uVar = this.f90141d;
                Iterator it = uVar.f90180d.f90143e.iterator();
                int i16 = -1;
                int i17 = -1;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    i17++;
                    i8 i8Var = ((fo1.a) it.next()).f232274b;
                    if (i8Var != null && i8Var.getMsgId() == j16) {
                        i16 = i17;
                        break;
                    }
                }
                f0 f0Var2 = uVar.f90147b;
                GridLayoutManager gridLayoutManager = (GridLayoutManager) uVar.b(f0Var2.getContext());
                int iW = gridLayoutManager.w();
                int iY = gridLayoutManager.y();
                m2.j("MicroMsg.ChooseMsgFileUIController", "[getPhotoInfo] msgId:%s pos:%s [%s:%s]", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(iW), Integer.valueOf(iY));
                if (i16 >= iW && i16 <= iY && (childAt = f0Var2.getChildAt(i16 - iW)) != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    int i18 = iArr[0];
                    ie ieVar = galleryPhotoInfoEvent.f51701h;
                    ieVar.f213147a = i18;
                    ieVar.f213148b = iArr[1];
                    ieVar.f213149c = childAt.getWidth();
                    ieVar.f213150d = childAt.getHeight();
                }
                return false;
            }
        };
    }

    public static go1.b a(u uVar) {
        return uVar.f90147b.X5();
    }

    public RecyclerView.LayoutManager b(Context context) {
        if (this.f90182f == null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 4);
            this.f90182f = gridLayoutManager;
            gridLayoutManager.B = new q(this);
        }
        return this.f90182f;
    }

    public void c(boolean z16, String str, String str2) {
        if (z16) {
            this.f90148c.clear();
            this.f90183g = 0;
        }
        this.f90180d.f90149h = true;
        this.f90147b.O(z16);
        j1.i();
        j1.e().j(new t(this, str, str2, z16));
    }
}
