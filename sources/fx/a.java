package fx;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e9;
import com.tencent.mm.vfs.a7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import dl.s2;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import mv0.q0;

/* loaded from: classes6.dex */
public class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        Throwable th6;
        InputStream inputStreamD;
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        if (s2Var.f214046a == 47 && s2Var.f214047b == 1) {
            InputStream inputStream = null;
            m2.j("MicroMsg.CheckRegionCodeListener", "going to update region code.", null);
            String str = checkResUpdateCacheFileEvent.f51400g.f214048c;
            r6 r6Var = new r6(z7.a(str));
            if (r6Var.m()) {
                HashMap map = new HashMap();
                try {
                    try {
                        inputStreamD = w6.D(r6Var);
                        try {
                            InputStreamReader inputStreamReader = new InputStreamReader(inputStreamD, ProtocolPackage.ServerEncoding);
                            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                            String strC = null;
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                String[] strArrSplit = line.trim().split("\\|");
                                if (strArrSplit.length < 2 || x8.K0(strArrSplit[0]) || x8.K0(strArrSplit[1])) {
                                    m2.e("MicroMsg.SubCorePacakge", "dispatch regioncode, error line = " + line, null);
                                } else {
                                    BufferedWriter bufferedWriter = (BufferedWriter) map.get(strArrSplit[0]);
                                    if (bufferedWriter == null) {
                                        strC = e9.k().c(strArrSplit[0]);
                                        if (!x8.K0(strC)) {
                                            r6 r6Var2 = new r6(strC);
                                            if (!r6Var2.m()) {
                                                r6Var2.k();
                                            }
                                            BufferedWriter bufferedWriter2 = new BufferedWriter(new a7(r6Var2));
                                            map.put(strArrSplit[0], bufferedWriter2);
                                            bufferedWriter = bufferedWriter2;
                                        }
                                    }
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.append(strArrSplit[1]);
                                    stringBuffer.append('|');
                                    stringBuffer.append(strArrSplit[2]);
                                    stringBuffer.append('\n');
                                    bufferedWriter.write(stringBuffer.toString());
                                }
                            }
                            for (BufferedWriter bufferedWriter3 : map.values()) {
                                if (bufferedWriter3 != null) {
                                    bufferedWriter3.flush();
                                }
                            }
                            if (!x8.K0(strC)) {
                                r6[] r6VarArrF = new r6(strC).r().F(new q0());
                                for (r6 r6Var3 : r6VarArrF) {
                                    e9.k().d(r6Var3, r6Var3.r());
                                }
                                e9.k().a();
                            }
                            bufferedReader.close();
                            inputStreamReader.close();
                            r6Var.l();
                            if (inputStreamD != null) {
                                try {
                                    inputStreamD.close();
                                } catch (IOException e16) {
                                    m2.n("MicroMsg.SubCorePacakge", e16, "", new Object[0]);
                                }
                            }
                            for (BufferedWriter bufferedWriter4 : map.values()) {
                                if (bufferedWriter4 != null) {
                                    bufferedWriter4.close();
                                }
                            }
                        } catch (Exception e17) {
                            e = e17;
                            inputStream = inputStreamD;
                            m2.n("MicroMsg.SubCorePacakge", e, "", new Object[0]);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e18) {
                                    m2.n("MicroMsg.SubCorePacakge", e18, "", new Object[0]);
                                }
                            }
                            for (BufferedWriter bufferedWriter5 : map.values()) {
                                if (bufferedWriter5 != null) {
                                    bufferedWriter5.close();
                                }
                            }
                            return false;
                        } catch (Throwable th7) {
                            th6 = th7;
                            if (inputStreamD != null) {
                                try {
                                    inputStreamD.close();
                                } catch (IOException e19) {
                                    m2.n("MicroMsg.SubCorePacakge", e19, "", new Object[0]);
                                    throw th6;
                                }
                            }
                            for (BufferedWriter bufferedWriter6 : map.values()) {
                                if (bufferedWriter6 != null) {
                                    bufferedWriter6.close();
                                }
                            }
                            throw th6;
                        }
                    } catch (Throwable th8) {
                        th6 = th8;
                        inputStreamD = inputStream;
                    }
                } catch (Exception e26) {
                    e = e26;
                }
            } else {
                m2.e("MicroMsg.SubCorePacakge", "update regioncode failed, file not exist, packagePath:".concat(str), null);
            }
        }
        return false;
    }
}
