package wm4;

import com.tencent.mm.xeffect.WeEffectRender;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public final class h1 extends g1 {

    /* renamed from: g */
    public String f393772g;

    /* renamed from: h */
    public String f393773h;

    /* renamed from: i */
    public int f393774i;

    /* renamed from: j */
    public boolean f393775j;

    /* renamed from: k */
    public final Map f393776k = new LinkedHashMap();

    @Override // wm4.g1
    public void c(String str, String str2) {
        ((LinkedHashMap) this.f393776k).clear();
        this.f393772g = str;
        this.f393773h = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MakeUpSuitEffect", "#change makeupRes=" + str + " filterRes=" + str2, null);
        if (!this.f393764a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MakeUpSuitEffect", "This effect is not attached!", null);
        }
        if (this.f393764a) {
            this.f393767d = 0;
            ArrayList arrayList = this.f393768e;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                oh5.l lVar = (oh5.l) it.next();
                WeEffectRender.nRemoveResource(this.f393766c, ((Number) lVar.f319907d).longValue());
                WeEffectRender.a(this.f393766c, ((Number) lVar.f319907d).longValue(), null);
            }
            arrayList.clear();
            WeEffectRender.nRemoveFilter(this.f393766c, this.f393769f);
            this.f393769f = 0L;
            if (str != null) {
                if (!(str.length() == 0)) {
                    long[] jArrNAddEffectMaterialsFolder = WeEffectRender.nAddEffectMaterialsFolder(this.f393766c, str);
                    StringBuilder sb6 = new StringBuilder("#change after nAddEffectMaterialsFolder ptr.size=");
                    sb6.append(jArrNAddEffectMaterialsFolder != null ? Integer.valueOf(jArrNAddEffectMaterialsFolder.length) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MakeUpSuitEffect", sb6.toString(), null);
                    if (jArrNAddEffectMaterialsFolder != null) {
                        if (!(jArrNAddEffectMaterialsFolder.length == 0)) {
                            for (long j16 : jArrNAddEffectMaterialsFolder) {
                                int iNGetResourceType = WeEffectRender.nGetResourceType(this.f393766c, j16);
                                arrayList.add(new oh5.l(Long.valueOf(j16), Integer.valueOf(iNGetResourceType)));
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MakeUpSuitEffect", "#change objId=" + j16 + " objectType=" + iNGetResourceType, null);
                            }
                            y3 y3Var = k4.R;
                            this.f393767d = 47232;
                        }
                    }
                }
            }
            if (str2 != null) {
                if (str2.length() > 0) {
                    this.f393769f = WeEffectRender.nCreateFilterWithConfig(this.f393766c, str2);
                }
            }
        }
    }

    public void d(int i16) {
        this.f393774i = i16;
        if (!this.f393764a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MakeUpSuitEffect", "This effect is not attached!", null);
        }
        if (this.f393764a) {
            long j16 = this.f393769f;
            if (j16 <= 0) {
                return;
            }
            WeEffectRender.nSetFilterColorWeight(this.f393766c, j16, i16 / 100.0f);
        }
    }

    public void e(int i16, int i17) {
        Object next;
        this.f393776k.put(Integer.valueOf(i16), Integer.valueOf(i17));
        if (!this.f393764a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MakeUpSuitEffect", "This effect is not attached!", null);
        }
        if (this.f393764a) {
            float f16 = i17 / 100.0f;
            Iterator it = this.f393768e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((Number) ((oh5.l) next).f319908e).intValue() == i16) {
                        break;
                    }
                }
            }
            oh5.l lVar = (oh5.l) next;
            if (lVar != null) {
                oh5.l lVar2 = ((Number) lVar.f319908e).intValue() >= 0 ? lVar : null;
                if (lVar2 != null) {
                    WeEffectRender.nSetMakeUpAlpha(this.f393766c, ((Number) lVar2.f319907d).longValue(), f16);
                }
            }
        }
    }
}
