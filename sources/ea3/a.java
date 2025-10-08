package ea3;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.appbrand.jsapi.pay.e2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import da3.o2;
import java.util.ArrayList;
import java.util.Iterator;
import on0.f;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f220023d;

    public a(b bVar) {
        this.f220023d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strD;
        boolean zH;
        this.f220023d.getClass();
        m2.j("MicroMsg.PieceCacheCleanController", "scanMusicFile", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ia3.b bVarDa = o2.da();
        bVarDa.getClass();
        String str = String.format("SELECT * from %s WHERE updateTime < ? AND  musicType  <> 4  AND musicType  <> 10  AND musicType  <> 11   order by updateTime DESC limit 10", "Music");
        long jCurrentTimeMillis2 = System.currentTimeMillis() - 86400000;
        ArrayList arrayList = new ArrayList();
        Cursor cursorJ = bVarDa.f268928e.j(str, new String[]{String.valueOf(jCurrentTimeMillis2)});
        while (cursorJ.moveToNext()) {
            ia3.a aVar = new ia3.a();
            aVar.convertFrom(cursorJ);
            arrayList.add(aVar);
        }
        cursorJ.close();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ia3.a aVar2 = (ia3.a) it.next();
            String str2 = aVar2.field_songWifiUrl;
            if (str2 == null) {
                str2 = aVar2.field_songWebUrl;
            }
            if (!TextUtils.isEmpty(str2) && (zH = w6.h((strD = pa3.c.d(str2))))) {
                m2.j("MicroMsg.PieceCacheCleanController", "delete music file,  %s, result:%b", strD, Boolean.valueOf(zH));
            }
        }
        ia3.b bVarDa2 = o2.da();
        bVarDa2.getClass();
        String str3 = String.format("SELECT * from %s WHERE updateTime < ? AND musicType <> ?  order by updateTime DESC limit 10", "Music");
        long jCurrentTimeMillis3 = System.currentTimeMillis() - 604800000;
        ArrayList arrayList2 = new ArrayList();
        Cursor cursorJ2 = bVarDa2.f268928e.j(str3, new String[]{String.valueOf(jCurrentTimeMillis3), String.valueOf(6)});
        while (cursorJ2.moveToNext()) {
            ia3.a aVar3 = new ia3.a();
            aVar3.convertFrom(cursorJ2);
            arrayList2.add(aVar3);
        }
        cursorJ2.close();
        arrayList2.addAll(arrayList);
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            ia3.a aVar4 = (ia3.a) it5.next();
            String strC = pa3.c.c(aVar4.field_musicId, true);
            String strC2 = pa3.c.c(aVar4.field_musicId, false);
            String strE = pa3.c.e(aVar4.field_musicId, false);
            String strE2 = pa3.c.e(aVar4.field_musicId, true);
            w6.h(strC);
            w6.h(strC2);
            w6.h(strE);
            w6.h(strE2);
            ia3.b bVarDa3 = o2.da();
            String str4 = aVar4.field_musicId;
            ((f) bVarDa3.f268927d).remove(str4);
            ((f) bVarDa3.f268929f).remove(str4);
            m2.j("MicroMsg.PieceCacheCleanController", "delete music %d %s", Integer.valueOf(o2.da().f268928e.delete("Music", "musicId=?", new String[]{aVar4.field_musicId})), aVar4.field_musicId);
        }
        m2.j("MicroMsg.PieceCacheCleanController", "scanMusic UseTime=%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        ArrayList arrayList3 = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(e2.CTRL_INDEX);
        iDKey.SetKey(254);
        iDKey.SetValue((int) r4);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(e2.CTRL_INDEX);
        iDKey2.SetKey(255);
        iDKey2.SetValue(1L);
        arrayList3.add(iDKey);
        arrayList3.add(iDKey2);
        g0.INSTANCE.j(arrayList3, false, false);
    }
}
