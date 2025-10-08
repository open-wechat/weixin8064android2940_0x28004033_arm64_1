package com.tencent.mapsdk.internal;

import android.os.Handler;
import android.view.View;
import com.tencent.map.lib.models.AccessibleTouchItem;
import com.tencent.map.lib.models.MapExploreByTouchHelper;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.model.MapPoi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class pt extends MapExploreByTouchHelper implements fq {

    /* renamed from: a, reason: collision with root package name */
    public List<AccessibleTouchItem> f32215a;

    /* renamed from: b, reason: collision with root package name */
    public List<AccessibleTouchItem> f32216b;

    /* renamed from: c, reason: collision with root package name */
    public tr f32217c;

    /* renamed from: d, reason: collision with root package name */
    private Handler f32218d;

    public pt(View view, tr trVar) {
        super(view);
        this.f32215a = new ArrayList();
        this.f32216b = new ArrayList();
        this.f32218d = new Handler();
        this.f32217c = trVar;
        ((VectorMap) trVar.e_).a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    @Override // com.tencent.map.lib.models.MapExploreByTouchHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getTargetPoiItemIdx(float r6, float r7) {
        /*
            r5 = this;
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r0 = r5.accessibleTouchItems
            r1 = -1
            if (r0 == 0) goto L5b
            int r0 = r0.size()
            if (r0 <= 0) goto L5b
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r0 = r5.accessibleTouchItems
            if (r0 == 0) goto L36
            int r0 = r0.size()
            if (r0 <= 0) goto L36
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r0 = r5.accessibleTouchItems
            int r0 = r0.size()
            int r0 = r0 + (-1)
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r2 = r5.accessibleTouchItems
            java.lang.Object r2 = r2.get(r0)
            com.tencent.map.lib.models.AccessibleTouchItem r2 = (com.tencent.map.lib.models.AccessibleTouchItem) r2
            boolean r3 = r2 instanceof com.tencent.mapsdk.internal.pu
            if (r3 == 0) goto L36
            android.graphics.Rect r2 = r2.getBounds()
            int r3 = (int) r6
            int r4 = (int) r7
            boolean r2 = r2.contains(r3, r4)
            if (r2 == 0) goto L36
            goto L37
        L36:
            r0 = r1
        L37:
            if (r0 == r1) goto L3a
            return r0
        L3a:
            r0 = 0
        L3b:
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r2 = r5.accessibleTouchItems
            int r2 = r2.size()
            if (r0 >= r2) goto L5b
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r2 = r5.accessibleTouchItems
            java.lang.Object r2 = r2.get(r0)
            com.tencent.map.lib.models.AccessibleTouchItem r2 = (com.tencent.map.lib.models.AccessibleTouchItem) r2
            android.graphics.Rect r2 = r2.getBounds()
            int r3 = (int) r6
            int r4 = (int) r7
            boolean r2 = r2.contains(r3, r4)
            if (r2 == 0) goto L58
            return r0
        L58:
            int r0 = r0 + 1
            goto L3b
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.pt.getTargetPoiItemIdx(float, float):int");
    }

    @Override // com.tencent.map.lib.models.MapExploreByTouchHelper
    public final boolean onItemClicked(int i16) {
        AccessibleTouchItem accessibleTouchItem;
        if (i16 >= this.accessibleTouchItems.size() || (accessibleTouchItem = this.accessibleTouchItems.get(i16)) == null) {
            return false;
        }
        invalidateVirtualView(i16);
        sendEventForVirtualView(i16, 1);
        accessibleTouchItem.onClick();
        return true;
    }

    @Override // com.tencent.map.lib.models.MapExploreByTouchHelper
    public final void onTalkBackActivate(View view) {
        super.onTalkBackActivate(view);
        ((VectorMap) this.f32217c.e_).a(this);
        u();
    }

    @Override // com.tencent.map.lib.models.MapExploreByTouchHelper
    public final void onTalkBackDeActivate(View view) {
        super.onTalkBackDeActivate(view);
        ((VectorMap) this.f32217c.e_).b(this);
    }

    @Override // com.tencent.mapsdk.internal.fq
    public final void u() {
        this.f32218d.post(new Runnable() { // from class: com.tencent.mapsdk.internal.pt.1
            @Override // java.lang.Runnable
            public final void run() {
                pt.this.accessibleTouchItems.clear();
                pt.this.f32215a.clear();
                pt.this.f32216b.clear();
                if (pt.this.f32217c != null) {
                    List<an> listAi = pt.this.f32217c.ai();
                    tr trVar = pt.this.f32217c;
                    trVar.f33603ah.clear();
                    ne neVar = ((VectorMap) trVar.e_).f33928o;
                    an anVar = null;
                    ArrayList<MapPoi> arrayListQ = neVar == null ? null : neVar.Q();
                    trVar.f33603ah = arrayListQ;
                    if (listAi != null) {
                        for (an anVar2 : listAi) {
                            String contentDescription = anVar2.getContentDescription();
                            if (!hr.a(contentDescription)) {
                                if (contentDescription.startsWith(AccessibleTouchItem.MY_LOCATION_PREFIX)) {
                                    anVar = anVar2;
                                } else {
                                    pt.this.f32215a.add(new pu(pt.this.f32217c, anVar2));
                                }
                            }
                        }
                        Collections.sort(pt.this.f32215a);
                        pt.this.accessibleTouchItems.addAll(pt.this.f32215a);
                    }
                    if (arrayListQ != null) {
                        for (MapPoi mapPoi : arrayListQ) {
                            if (!hr.a(mapPoi.getName())) {
                                pt.this.f32216b.add(new pv(pt.this.f32217c, mapPoi));
                            }
                        }
                        Collections.sort(pt.this.f32216b);
                        pt.this.accessibleTouchItems.addAll(pt.this.f32216b);
                    }
                    if (anVar != null) {
                        pt.this.accessibleTouchItems.add(new pu(pt.this.f32217c, anVar));
                    }
                }
            }
        });
    }

    private int a(float f16, float f17) {
        List<AccessibleTouchItem> list = this.accessibleTouchItems;
        if (list == null || list.size() <= 0) {
            return -1;
        }
        int size = this.accessibleTouchItems.size() - 1;
        AccessibleTouchItem accessibleTouchItem = this.accessibleTouchItems.get(size);
        if ((accessibleTouchItem instanceof pu) && accessibleTouchItem.getBounds().contains((int) f16, (int) f17)) {
            return size;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mapsdk.internal.pp r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L3
            return
        L3:
            java.lang.String r0 = r7.getContentDescription()
            boolean r1 = com.tencent.mapsdk.internal.hr.a(r0)
            if (r1 == 0) goto Le
            return
        Le:
            com.tencent.mapsdk.internal.tr r1 = r7.F
            r2 = 1
            if (r1 == 0) goto L35
            android.graphics.Rect r1 = r7.j()
            com.tencent.mapsdk.internal.tr r3 = r7.F
            int r3 = r3.aj()
            com.tencent.mapsdk.internal.tr r4 = r7.F
            int r4 = r4.ak()
            int r5 = r1.left
            if (r5 < 0) goto L35
            int r5 = r1.top
            if (r5 < 0) goto L35
            int r5 = r1.right
            if (r5 > r3) goto L35
            int r1 = r1.bottom
            if (r1 > r4) goto L35
            r1 = r2
            goto L36
        L35:
            r1 = 0
        L36:
            if (r1 != 0) goto L39
            return
        L39:
            com.tencent.mapsdk.internal.pu r1 = new com.tencent.mapsdk.internal.pu
            com.tencent.mapsdk.internal.tr r3 = r6.f32217c
            r1.<init>(r3, r7)
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r7 = r6.accessibleTouchItems
            int r7 = r7.size()
            if (r7 <= 0) goto L5c
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r7 = r6.accessibleTouchItems
            int r3 = r7.size()
            int r3 = r3 - r2
            java.lang.Object r7 = r7.get(r3)
            com.tencent.map.lib.models.AccessibleTouchItem r7 = (com.tencent.map.lib.models.AccessibleTouchItem) r7
            if (r7 == 0) goto L5c
            boolean r2 = r7 instanceof com.tencent.mapsdk.internal.pu
            if (r2 == 0) goto L5c
            goto L5d
        L5c:
            r7 = 0
        L5d:
            java.lang.String r2 = "\u6211\u7684\u4f4d\u7f6e"
            boolean r0 = r0.startsWith(r2)
            if (r0 == 0) goto L6c
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r7 = r6.accessibleTouchItems
            r7.add(r1)
            return
        L6c:
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r0 = r6.accessibleTouchItems
            r0.clear()
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r0 = r6.f32215a
            r0.add(r1)
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r0 = r6.f32215a
            java.util.Collections.sort(r0)
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r0 = r6.accessibleTouchItems
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r1 = r6.f32215a
            r0.addAll(r1)
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r0 = r6.accessibleTouchItems
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r1 = r6.f32216b
            r0.addAll(r1)
            if (r7 == 0) goto L90
            java.util.List<com.tencent.map.lib.models.AccessibleTouchItem> r0 = r6.accessibleTouchItems
            r0.add(r7)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.pt.a(com.tencent.mapsdk.internal.pp):void");
    }

    private void a() {
        ((VectorMap) this.f32217c.e_).b(this);
        this.accessibleTouchItems.clear();
        this.f32215a.clear();
        this.f32216b.clear();
    }
}
