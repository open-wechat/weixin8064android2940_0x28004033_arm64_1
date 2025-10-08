package g51;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final float f236124a;

    /* renamed from: b, reason: collision with root package name */
    public final float f236125b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f236126c;

    /* renamed from: d, reason: collision with root package name */
    public final d f236127d;

    /* renamed from: e, reason: collision with root package name */
    public final b f236128e;

    /* renamed from: f, reason: collision with root package name */
    public final a f236129f;

    public e(f fVar, float f16, float f17, d dVar, ArrayList arrayList, b bVar, a aVar) {
        this.f236124a = -1.0f;
        this.f236125b = -1.0f;
        this.f236126c = null;
        this.f236127d = null;
        this.f236128e = null;
        this.f236129f = null;
        this.f236124a = f16;
        this.f236125b = f17;
        this.f236126c = arrayList;
        this.f236127d = dVar;
        this.f236128e = bVar;
        this.f236129f = aVar;
    }

    public HashMap a() {
        HashMap map = new HashMap();
        map.put("x", Float.valueOf(this.f236124a));
        map.put("y", Float.valueOf(this.f236125b));
        d dVar = this.f236127d;
        if (dVar != null) {
            dVar.getClass();
            HashMap map2 = new HashMap(4);
            map2.put("originX", Float.valueOf(dVar.f236120a));
            map2.put("originY", Float.valueOf(dVar.f236121b));
            map2.put("width", Float.valueOf(dVar.f236122c));
            map2.put("height", Float.valueOf(dVar.f236123d));
            map.put("detectRect", map2);
        }
        ArrayList arrayList = this.f236126c;
        if (arrayList != null) {
            map.put("pointArray", arrayList);
        }
        b bVar = this.f236128e;
        if (bVar != null) {
            bVar.getClass();
            HashMap map3 = new HashMap(5);
            map3.put("global", Float.valueOf(bVar.f236108a));
            map3.put("leftEye", Float.valueOf(bVar.f236109b));
            map3.put("rightEye", Float.valueOf(bVar.f236110c));
            map3.put("mouth", Float.valueOf(bVar.f236111d));
            map3.put("nose", Float.valueOf(bVar.f236112e));
            map.put("confArray", map3);
        }
        a aVar = this.f236129f;
        if (aVar != null) {
            aVar.getClass();
            HashMap map4 = new HashMap(3);
            map4.put("pitch", Float.valueOf(aVar.f236105a));
            map4.put("roll", Float.valueOf(aVar.f236106b));
            map4.put("yaw", Float.valueOf(aVar.f236107c));
            map.put("angleArray", map4);
        }
        return map;
    }
}
