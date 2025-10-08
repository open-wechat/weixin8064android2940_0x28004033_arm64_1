package gx2;

import android.util.Base64;
import com.tencent.mm.autogen.mmdata.rpt.SoliotaireJoinStruct;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;
import nt0.w1;

/* loaded from: classes7.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ hx2.a f256800d;

    /* renamed from: e */
    public final /* synthetic */ hx2.a f256801e;

    /* renamed from: f */
    public final /* synthetic */ int f256802f;

    public l(p pVar, hx2.a aVar, hx2.a aVar2, int i16) {
        this.f256800d = aVar;
        this.f256801e = aVar2;
        this.f256802f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size;
        int size2;
        String str;
        hx2.a aVar = this.f256801e;
        hx2.a aVar2 = this.f256800d;
        if (aVar2 == null) {
            size = aVar.N.size();
            str = aVar.K;
            size2 = 0;
        } else {
            HashSet hashSet = new HashSet();
            HashMap map = new HashMap();
            for (int i16 = 1; i16 <= aVar2.N.size(); i16++) {
                hx2.b bVar = (hx2.b) aVar2.N.get(Integer.valueOf(i16));
                if (bVar != null && x8.D0(bVar.f265584a, w1.s())) {
                    hashSet.add(bVar);
                    map.put(bVar.f265588e, bVar);
                }
            }
            int i17 = 0;
            String str2 = "";
            size = 0;
            for (int i18 = 1; i18 <= aVar.N.size(); i18++) {
                hx2.b bVar2 = (hx2.b) aVar.N.get(Integer.valueOf(i18));
                if (x8.D0(bVar2.f265584a, w1.s())) {
                    if (hashSet.contains(bVar2)) {
                        i17++;
                    } else {
                        size++;
                        if (x8.K0(str2)) {
                            str2 = bVar2.f265586c;
                        }
                    }
                }
            }
            String str3 = str2;
            size2 = hashSet.size() - i17;
            str = str3;
        }
        if (x8.K0(str)) {
            str = aVar.K;
        }
        SoliotaireJoinStruct soliotaireJoinStruct = new SoliotaireJoinStruct();
        soliotaireJoinStruct.f57898j = soliotaireJoinStruct.b("Identifier", aVar.field_key, true);
        soliotaireJoinStruct.f57892d = soliotaireJoinStruct.b("ChatName", aVar.field_username, true);
        soliotaireJoinStruct.f57893e = soliotaireJoinStruct.b("LaunchUserName", aVar.field_creator, true);
        soliotaireJoinStruct.f57894f = aVar.field_msgSvrId;
        soliotaireJoinStruct.f57895g = size2;
        soliotaireJoinStruct.f57896h = size;
        soliotaireJoinStruct.f57897i = this.f256802f;
        soliotaireJoinStruct.f57899k = soliotaireJoinStruct.b("Punctuation", Base64.encodeToString(str.getBytes(), 0), true);
        Base64.encodeToString(str.getBytes(), 0);
        soliotaireJoinStruct.k();
    }
}
