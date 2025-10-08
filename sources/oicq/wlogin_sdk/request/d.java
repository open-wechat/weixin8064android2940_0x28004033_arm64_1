package oicq.wlogin_sdk.request;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.TreeMap;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.SecretKeySpec;
import oicq.wlogin_sdk.sharemem.WloginSigInfo;
import oicq.wlogin_sdk.sharemem.WloginSimpleInfo;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class d {

    /* renamed from: a */
    public final Context f320155a;

    /* renamed from: b */
    public final TreeMap f320156b = new TreeMap();

    public d(Context context) {
        this.f320155a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x013d A[Catch: Exception -> 0x0170, TryCatch #0 {Exception -> 0x0170, blocks: (B:191:0x0119, B:193:0x0124, B:195:0x0138, B:198:0x0141, B:200:0x0144, B:196:0x013d), top: B:234:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x019b A[Catch: Exception -> 0x01ce, TryCatch #3 {Exception -> 0x01ce, blocks: (B:205:0x0170, B:207:0x017c, B:209:0x0190, B:211:0x0196, B:214:0x019f, B:216:0x01a2, B:212:0x019b), top: B:240:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x016b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x01c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x01fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.TreeMap c(android.content.Context r20, java.lang.String r21) throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oicq.wlogin_sdk.request.d.c(android.content.Context, java.lang.String):java.util.TreeMap");
    }

    public static int f(Context context, String str, byte[] bArr) throws SQLException {
        a aVar;
        a aVar2 = null;
        try {
            aVar = new a(context, str, null, 1);
        } catch (Exception e16) {
            e = e16;
        }
        try {
            SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
            try {
                writableDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + str + " (ID INTEGER PRIMARY KEY, " + str + " BLOB);");
                try {
                    Cursor cursorQuery = writableDatabase.query(str, new String[]{"ID"}, "ID=0", null, null, null, null);
                    if (cursorQuery.getCount() == 0) {
                        try {
                            writableDatabase.execSQL("insert into " + str + " (ID, " + str + ") values (?,?);", new Object[]{0, new byte[1]});
                        } catch (SQLException e17) {
                            util.r(e17);
                            cursorQuery.close();
                            aVar.close();
                            return -1022;
                        }
                    }
                    try {
                        writableDatabase.execSQL("update " + str + " set " + str + " =? where ID=0", new Object[]{bArr});
                        cursorQuery.close();
                        aVar.close();
                        return 0;
                    } catch (SQLException e18) {
                        util.r(e18);
                        cursorQuery.close();
                        aVar.close();
                        return -1022;
                    }
                } catch (SQLException e19) {
                    util.r(e19);
                    aVar.close();
                    return -1022;
                }
            } catch (SQLException e26) {
                util.r(e26);
                aVar.close();
                return -1022;
            }
        } catch (Exception e27) {
            e = e27;
            aVar2 = aVar;
            util.r(e);
            if (aVar2 != null) {
                aVar2.close();
            }
            return -1022;
        }
    }

    public synchronized WloginAllSigInfo a(long j16) {
        util.b("get_all_siginfo", "uin=" + j16);
        WloginAllSigInfo wloginAllSigInfo = (WloginAllSigInfo) this.f320156b.get(new Long(j16));
        if (wloginAllSigInfo != null) {
            return wloginAllSigInfo;
        }
        Context context = this.f320155a;
        if (context == null) {
            return null;
        }
        TreeMap treeMapC = c(context, "tk_file");
        if (treeMapC == null) {
            return null;
        }
        WloginAllSigInfo wloginAllSigInfo2 = (WloginAllSigInfo) treeMapC.get(new Long(j16));
        if (wloginAllSigInfo2 == null) {
            util.b("get_all_siginfo", "null");
            return null;
        }
        this.f320156b.put(new Long(j16), wloginAllSigInfo2);
        return wloginAllSigInfo2.get_clone();
    }

    public synchronized WloginSigInfo b(long j16, long j17) {
        util.b("get_siginfo", "uin=" + j16 + "appid=" + j17);
        WloginAllSigInfo wloginAllSigInfoA = a(j16);
        if (wloginAllSigInfoA == null) {
            return null;
        }
        WloginSigInfo wloginSigInfo = wloginAllSigInfoA._tk_map.get(new Long(j17));
        if (wloginSigInfo == null) {
            return null;
        }
        return wloginSigInfo;
    }

    public synchronized int d(long j16, long j17, long j18, long j19, long j26, long j27, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, byte[] bArr9, byte[] bArr10, byte[] bArr11, byte[] bArr12, byte[] bArr13, byte[] bArr14, byte[] bArr15, byte[] bArr16, byte[][] bArr17) {
        int iPut_siginfo;
        WloginSigInfo wloginSigInfo;
        byte[] bArr18;
        WloginAllSigInfo wloginAllSigInfo = (WloginAllSigInfo) this.f320156b.get(new Long(j16));
        if (wloginAllSigInfo == null) {
            wloginAllSigInfo = new WloginAllSigInfo();
        }
        byte[] bArr19 = new byte[0];
        WloginSigInfo wloginSigInfo2 = wloginAllSigInfo._tk_map.get(new Long(j17));
        if (wloginSigInfo2 != null && (bArr18 = wloginSigInfo2._en_A1) != null) {
            bArr19 = (byte[]) bArr18.clone();
        }
        byte[] bArr20 = bArr19;
        wloginAllSigInfo._useInfo = new WloginSimpleInfo(j16, bArr, bArr2, bArr3, bArr4);
        iPut_siginfo = wloginAllSigInfo.put_siginfo(j17, j18, j19, j26, j27, bArr5, bArr6, bArr7, bArr8, bArr9, bArr10, bArr11, bArr12, bArr13, bArr14, bArr15, bArr16, bArr17);
        util.c("before put_siginfo, ret=" + iPut_siginfo);
        Context context = this.f320155a;
        if (context != null) {
            TreeMap treeMapC = c(context, "tk_file");
            if (treeMapC == null) {
                treeMapC = new TreeMap();
            }
            util.c("after loadTKTreeMap");
            treeMapC.put(new Long(j16), wloginAllSigInfo.get_clone());
            synchronized (this) {
                int iE = "tk_file" == "tk_file" ? e(treeMapC, "tk_file") : 0;
                util.c("after refreshTKTreeMap, ret=" + iE);
                iPut_siginfo = iE;
            }
        }
        if (iPut_siginfo != 0 && (wloginSigInfo = wloginAllSigInfo._tk_map.get(new Long(j17))) != null) {
            wloginSigInfo._en_A1 = (byte[]) bArr20.clone();
        }
        this.f320156b.put(new Long(j16), wloginAllSigInfo);
        return iPut_siginfo;
    }

    public synchronized int e(TreeMap treeMap, String str) {
        int iF;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(g.A, "DESede");
            Cipher cipher = Cipher.getInstance("DESede");
            cipher.init(1, secretKeySpec);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new CipherOutputStream(byteArrayOutputStream, cipher));
            objectOutputStream.writeObject(treeMap);
            objectOutputStream.close();
            iF = f(this.f320155a, str, byteArrayOutputStream.toByteArray());
        } catch (Exception e16) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
            e16.printStackTrace(printWriter);
            printWriter.flush();
            stringWriter.flush();
            util.d("exception", stringWriter.toString());
            iF = -1022;
        }
        return iF;
    }
}
