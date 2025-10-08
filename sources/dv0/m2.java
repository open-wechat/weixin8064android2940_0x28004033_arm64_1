package dv0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.vfs.w6;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import nt0.n8;
import wq4.b4;
import wq4.nh5;
import wq4.oh5;

/* loaded from: classes9.dex */
public class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f216382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f216383e;

    public m2(int i16, int i17) {
        this.f216382d = i16;
        this.f216383e = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        ArrayList arrayList;
        BufferedReader bufferedReader;
        String line;
        BufferedReader bufferedReader2 = null;
        BufferedReader bufferedReader3 = null;
        Cursor cursorX = ((o3) n8.b().r()).x(null, null, new ArrayList());
        while (cursorX.moveToNext()) {
            d3 d3Var = new d3();
            d3Var.convertFrom(cursorX);
            n2.f216390b.add(d3Var);
        }
        cursorX.close();
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(w6.F(vj0.b.D() + "/testaddmsg.txt")));
                int i16 = 0;
                while (true) {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        i16++;
                        String[] strArrSplit = line.split("###");
                        if (strArrSplit == null || strArrSplit.length != 3) {
                            Object[] objArr = new Object[2];
                            objArr[0] = Integer.valueOf(i16);
                            objArr[1] = Integer.valueOf(strArrSplit == null ? -1 : strArrSplit.length);
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TestSyncAddMsg", "readMsgFromFile parse line %d failed : len:%d ", objArr);
                        } else {
                            b4 b4Var = new b4();
                            oh5 oh5Var = new oh5();
                            oh5Var.f406577d = nt0.w1.s();
                            oh5Var.f406578e = true;
                            b4Var.f395285f = oh5Var;
                            b4Var.f395288i = 2;
                            nh5 nh5Var = new nh5();
                            nh5Var.d(new byte[0]);
                            b4Var.f395290n = nh5Var;
                            b4Var.f395286g = x8.O(strArrSplit[0], 0);
                            b4Var.f395289m = x8.O(strArrSplit[1], 0);
                            oh5 oh5Var2 = new oh5();
                            oh5Var2.f406577d = strArrSplit[2];
                            oh5Var2.f406578e = true;
                            b4Var.f395287h = oh5Var2;
                            n2.f216389a.add(b4Var);
                        }
                    } catch (Exception e16) {
                        e = e16;
                        bufferedReader3 = bufferedReader;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TestSyncAddMsg", "readMsgFromFile failed e:%s", e.getMessage());
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TestSyncAddMsg", e, "", new Object[0]);
                        bufferedReader3.close();
                        bufferedReader2 = bufferedReader3;
                        arrayList = n2.f216390b;
                        if (arrayList.size() > 0) {
                        }
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TestSyncAddMsg", "syncAddMsg get source failed cmd:%d contact:%d", Integer.valueOf(n2.f216389a.size()), Integer.valueOf(arrayList.size()));
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            bufferedReader.close();
                        } catch (Exception unused) {
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
                bufferedReader2 = line;
            } catch (Exception e17) {
                e = e17;
            }
            arrayList = n2.f216390b;
            if (arrayList.size() > 0 || n2.f216389a.size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TestSyncAddMsg", "syncAddMsg get source failed cmd:%d contact:%d", Integer.valueOf(n2.f216389a.size()), Integer.valueOf(arrayList.size()));
            } else {
                new e4(rg0.j1.e().a(), (d4) new l2(this), true).c(3000L, 3000L);
            }
        } catch (Throwable th7) {
            th = th7;
            bufferedReader = bufferedReader2;
        }
    }
}
