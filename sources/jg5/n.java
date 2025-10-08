package jg5;

import com.tencent.tencentmap.mapsdk.map.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;

/* loaded from: classes11.dex */
public class n implements TencentMap.OnIndoorStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TencentMap.OnIndoorStateChangeListener f279872d;

    public n(r rVar, TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener) {
        this.f279872d = onIndoorStateChangeListener;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnIndoorStateChangeListener
    public boolean onIndoorBuildingDeactivated() {
        TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener = this.f279872d;
        if (onIndoorStateChangeListener == null) {
            return false;
        }
        return onIndoorStateChangeListener.onIndoorBuildingDeactivated();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnIndoorStateChangeListener
    public boolean onIndoorBuildingFocused() {
        TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener = this.f279872d;
        if (onIndoorStateChangeListener == null) {
            return false;
        }
        return onIndoorStateChangeListener.onIndoorBuildingFocused();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnIndoorStateChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onIndoorLevelActivated(com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding r7) {
        /*
            r6 = this;
            com.tencent.tencentmap.mapsdk.map.TencentMap$OnIndoorStateChangeListener r0 = r6.f279872d
            if (r0 != 0) goto L6
            r7 = 0
            return r7
        L6:
            r1 = 0
            if (r7 != 0) goto La
            goto L50
        La:
            java.util.List r2 = r7.getLevels()
            if (r2 != 0) goto L11
            goto L2d
        L11:
            java.util.concurrent.CopyOnWriteArrayList r3 = new java.util.concurrent.CopyOnWriteArrayList
            r3.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r3.iterator()
        L1f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r3.next()
            com.tencent.tencentmap.mapsdk.maps.model.IndoorLevel r4 = (com.tencent.tencentmap.mapsdk.maps.model.IndoorLevel) r4
            if (r4 != 0) goto L2f
        L2d:
            r2 = r1
            goto L3c
        L2f:
            com.tencent.mapsdk.raster.model.IndoorLevel r5 = new com.tencent.mapsdk.raster.model.IndoorLevel
            java.lang.String r4 = r4.getName()
            r5.<init>(r4)
            r2.add(r5)
            goto L1f
        L3c:
            if (r2 != 0) goto L3f
            goto L50
        L3f:
            com.tencent.mapsdk.raster.model.IndoorBuilding r1 = new com.tencent.mapsdk.raster.model.IndoorBuilding
            java.lang.String r3 = r7.getBuidlingId()
            java.lang.String r4 = r7.getBuildingName()
            int r7 = r7.getActiveLevelIndex()
            r1.<init>(r3, r4, r2, r7)
        L50:
            boolean r7 = r0.onIndoorLevelActivated(r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jg5.n.onIndoorLevelActivated(com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding):boolean");
    }
}
