package qk;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nk.i;
import nk.k;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: j, reason: collision with root package name */
    public static int f337727j = 18432;

    /* renamed from: a, reason: collision with root package name */
    public int f337728a;

    /* renamed from: b, reason: collision with root package name */
    public int f337729b;

    /* renamed from: c, reason: collision with root package name */
    public int f337730c;

    /* renamed from: d, reason: collision with root package name */
    public int f337731d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f337732e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f337733f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f337734g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f337735h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public g f337736i;

    public d() {
        c cVar = new c();
        this.f337736i = cVar;
        if (cVar.f337726a == null) {
            cVar.f337726a = new h();
        }
    }

    public byte[] a(List list) {
        Object obj;
        k kVar;
        int iIntValue;
        byte[] bArr;
        int length;
        int i16;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z16 = list.size() > 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kk.e eVar = (kk.e) it.next();
            if (eVar == null || eVar.f290825f == null || TextUtils.isEmpty(eVar.f290820a)) {
                int i17 = uk.b.f373543a;
                obj = null;
                m2.j("MicroMsg.Mix.AudioSyncMixController", "track or pcmData is null, or audioId is empty", null);
            } else {
                HashMap map = this.f337733f;
                if (map.containsKey(eVar.f290820a)) {
                    kVar = (k) map.get(eVar.f290820a);
                } else {
                    i iVar = new i(eVar.f290820a, eVar.f290821b, eVar.f290822c, eVar.f290823d, this.f337728a, this.f337729b, this.f337730c);
                    map.put(eVar.f290820a, iVar);
                    kVar = iVar;
                }
                kk.e eVar2 = new kk.e();
                byte[] bArrA = kVar.a(eVar.f290825f);
                eVar2.f290825f = bArrA;
                String str = eVar.f290820a;
                eVar2.f290820a = str;
                eVar2.f290824e = eVar.f290824e;
                eVar2.f290822c = eVar.f290822c;
                eVar2.f290821b = eVar.f290821b;
                eVar2.f290823d = eVar.f290823d;
                if (z16 && bArrA != null && bArrA.length != 0) {
                    HashMap map2 = this.f337734g;
                    boolean zContainsKey = map2.containsKey(str);
                    HashMap map3 = this.f337735h;
                    if (zContainsKey) {
                        bArr = (byte[]) map2.get(eVar2.f290820a);
                        iIntValue = ((Integer) map3.get(eVar2.f290820a)).intValue();
                    } else {
                        iIntValue = 0;
                        bArr = null;
                    }
                    if (iIntValue <= 0 || bArr == null) {
                        int length2 = bArrA.length;
                        int i18 = this.f337731d;
                        if (length2 < i18) {
                            byte[] bArr2 = new byte[i18];
                            Arrays.fill(bArr2, 0, i18, (byte) 0);
                            System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
                            eVar2.f290825f = bArr2;
                        } else if (bArrA.length > i18) {
                            byte[] bArr3 = new byte[i18];
                            Arrays.fill(bArr3, 0, i18, (byte) 0);
                            System.arraycopy(bArrA, 0, bArr3, 0, this.f337731d);
                            eVar2.f290825f = bArr3;
                            if (bArr == null) {
                                int length3 = bArrA.length;
                                int length4 = f337727j;
                                if (length3 > length4) {
                                    length4 = bArrA.length;
                                }
                                f337727j = length4;
                                bArr = new byte[length4];
                            }
                            Arrays.fill(bArr, 0, f337727j, (byte) 0);
                            int i19 = this.f337731d;
                            System.arraycopy(bArrA, i19, bArr, 0, bArrA.length - i19);
                            map3.put(eVar2.f290820a, Integer.valueOf(bArrA.length - this.f337731d));
                            map2.put(eVar2.f290820a, bArr);
                        }
                    } else {
                        int length5 = bArrA.length;
                        int i26 = f337727j - iIntValue;
                        if (length5 <= i26) {
                            System.arraycopy(bArrA, 0, bArr, iIntValue, bArrA.length);
                            length = bArrA.length;
                        } else {
                            System.arraycopy(bArrA, 0, bArr, iIntValue, i26);
                            length = f337727j - iIntValue;
                        }
                        int i27 = iIntValue + length;
                        int i28 = this.f337731d;
                        if (i27 > i28) {
                            i16 = i27 - i28;
                            byte[] bArr4 = new byte[i28];
                            System.arraycopy(bArr, 0, bArr4, 0, i28);
                            eVar2.f290825f = bArr4;
                            byte[] bArr5 = new byte[i16];
                            System.arraycopy(bArr, this.f337731d, bArr5, 0, i16);
                            Arrays.fill(bArr, 0, f337727j, (byte) 0);
                            System.arraycopy(bArr5, 0, bArr, 0, i16);
                        } else {
                            byte[] bArr6 = new byte[i28];
                            System.arraycopy(bArr, 0, bArr6, 0, i27);
                            eVar2.f290825f = bArr6;
                            Arrays.fill(bArr, 0, f337727j, (byte) 0);
                            i16 = 0;
                        }
                        map3.put(eVar2.f290820a, Integer.valueOf(i16));
                        map2.put(eVar2.f290820a, bArr);
                    }
                }
                if (eVar2.f290825f.equals(eVar.f290825f)) {
                    byte[] bArr7 = eVar2.f290825f;
                    byte[] bArr8 = new byte[bArr7.length];
                    System.arraycopy(bArr7, 0, bArr8, 0, bArr7.length);
                    eVar2.f290825f = bArr8;
                }
                eVar = eVar2;
                obj = null;
            }
            arrayList.add(eVar);
        }
        return b(arrayList);
    }

    public final byte[] b(List list) {
        if (list == null || list.isEmpty()) {
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioSyncMixController", "list is invalid", null);
            return null;
        }
        if (list.size() == 1) {
            return ((kk.e) list.get(0)).f290825f;
        }
        g gVar = this.f337736i;
        if (gVar == null) {
            int i17 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioSyncMixController", "mixer is null", null);
            return null;
        }
        kk.b bVarA = ((c) gVar).a(list);
        if (bVarA != null) {
            return bVarA.f290803c;
        }
        return null;
    }
}
