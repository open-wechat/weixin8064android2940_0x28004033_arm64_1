package e61;

import android.nfc.tech.IsoDep;
import android.nfc.tech.MifareClassic;
import android.nfc.tech.MifareUltralight;
import android.nfc.tech.Ndef;
import android.nfc.tech.NfcA;
import android.nfc.tech.NfcB;
import android.nfc.tech.NfcF;
import android.nfc.tech.NfcV;
import android.util.ArrayMap;
import d61.b0;
import d61.e;
import d61.f;
import java.util.ArrayList;
import java.util.Map;
import oh5.l;
import ph5.c1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class d {

    /* renamed from: h, reason: collision with root package name */
    public static final b f218963h;

    /* renamed from: i, reason: collision with root package name */
    public static final Map f218964i;

    /* renamed from: m, reason: collision with root package name */
    public static final Map f218965m;

    /* renamed from: n, reason: collision with root package name */
    public static final d f218966n;

    /* renamed from: o, reason: collision with root package name */
    public static final d f218967o;

    /* renamed from: p, reason: collision with root package name */
    public static final d f218968p;

    /* renamed from: q, reason: collision with root package name */
    public static final d f218969q;

    /* renamed from: r, reason: collision with root package name */
    public static final d f218970r;

    /* renamed from: s, reason: collision with root package name */
    public static final d f218971s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ d[] f218972t;

    /* renamed from: d, reason: collision with root package name */
    public final String f218973d;

    /* renamed from: e, reason: collision with root package name */
    public final String f218974e;

    /* renamed from: f, reason: collision with root package name */
    public final e f218975f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayMap f218976g = new ArrayMap();

    static {
        d dVar = new d("NFC_A", 0, "NFC-A", NfcA.class.getName(), b0.f208303a);
        f218966n = dVar;
        d dVar2 = new d("NFC_B", 1, "NFC-B", NfcB.class.getName(), null);
        f218967o = dVar2;
        d dVar3 = new d("ISO_DEP", 2, "ISO-DEP", IsoDep.class.getName(), f.f208310a);
        f218968p = dVar3;
        d dVar4 = new d("NFC_F", 3, "NFC-F", NfcF.class.getName(), null);
        f218969q = dVar4;
        d dVar5 = new d("NFC_V", 4, "NFC-V", NfcV.class.getName(), null);
        f218970r = dVar5;
        d dVar6 = new d("MIFARE_CLASSIC", 5, "MIFARE Classic", MifareClassic.class.getName(), null);
        d dVar7 = new d("MIFARE_ULTRALIGHT", 6, "MIFARE Ultralight", MifareUltralight.class.getName(), null);
        d dVar8 = new d("NDEF", 7, "NDEF", Ndef.class.getName(), null);
        f218971s = dVar8;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8};
        f218972t = dVarArr;
        wh5.b.a(dVarArr);
        f218963h = new b(null);
        d[] dVarArrValues = values();
        ArrayList arrayList = new ArrayList(dVarArrValues.length);
        for (d dVar9 : dVarArrValues) {
            arrayList.add(new l(dVar9.f218973d, dVar9));
        }
        f218964i = c1.o(arrayList);
        d[] dVarArrValues2 = values();
        ArrayList arrayList2 = new ArrayList(dVarArrValues2.length);
        for (d dVar10 : dVarArrValues2) {
            arrayList2.add(new l(dVar10.f218974e, dVar10.f218973d));
        }
        f218965m = c1.o(arrayList2);
    }

    public d(String str, int i16, String str2, String str3, e eVar) {
        this.f218973d = str2;
        this.f218974e = str3;
        this.f218975f = eVar;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f218972t.clone();
    }
}
