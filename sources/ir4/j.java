package ir4;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.Metadata;
import mr4.q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lir4/j;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-ai_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class j implements k0 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            String string = bundle.getString("page_name");
            int i16 = bundle.getInt("page_hash_code");
            long j16 = bundle.getLong("event_time");
            int i17 = bundle.getInt("tab_index");
            boolean z16 = bundle.getBoolean("is_fragment");
            String string2 = bundle.getString("page_event");
            int i18 = bundle.getInt("page_id");
            m2.j("MicroMsg.RedDotReporter", "other process call: pageEvent = [" + string2 + "] pageName [" + string + "] pageHash [" + i16 + "] eventTime [" + j16 + "] tabIndex [" + i17 + "] isFragment = [" + z16 + ']', null);
            if (string2 != null) {
                switch (string2.hashCode()) {
                    case -1411074045:
                        if (string2.equals("app_in")) {
                            n nVar = n.f272236a;
                            q3 q3VarV = nVar.v();
                            Message messageObtainMessage = nVar.v().obtainMessage();
                            messageObtainMessage.what = 1007;
                            messageObtainMessage.obj = h65.j.d(string, Long.valueOf(j16), Integer.valueOf(i16));
                            q3VarV.sendMessage(messageObtainMessage);
                            break;
                        }
                        break;
                    case -1057016867:
                        if (string2.equals("page_resume")) {
                            if (z16) {
                                q.f306458a.e(i17, j16);
                            }
                            n nVar2 = n.f272236a;
                            q3 q3VarV2 = nVar2.v();
                            Message messageObtainMessage2 = nVar2.v().obtainMessage();
                            messageObtainMessage2.what = 1000;
                            messageObtainMessage2.obj = h65.j.g(Long.valueOf(j16), Integer.valueOf(i18), string, Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17));
                            q3VarV2.sendMessage(messageObtainMessage2);
                            break;
                        }
                        break;
                    case -793616336:
                        if (string2.equals("app_out")) {
                            n nVar3 = n.f272236a;
                            q3 q3VarV3 = nVar3.v();
                            Message messageObtainMessage3 = nVar3.v().obtainMessage();
                            messageObtainMessage3.what = 1008;
                            messageObtainMessage3.obj = h65.j.d(string, Long.valueOf(j16), Integer.valueOf(i16));
                            q3VarV3.sendMessage(messageObtainMessage3);
                            break;
                        }
                        break;
                    case 1626506310:
                        if (string2.equals("page_pause")) {
                            if (z16) {
                                q.f306458a.d(i17, j16);
                            }
                            n nVar4 = n.f272236a;
                            q3 q3VarV4 = nVar4.v();
                            Message messageObtainMessage4 = nVar4.v().obtainMessage();
                            messageObtainMessage4.what = 1001;
                            messageObtainMessage4.obj = h65.j.g(Long.valueOf(j16), Integer.valueOf(i18), string, Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17));
                            q3VarV4.sendMessage(messageObtainMessage4);
                            break;
                        }
                        break;
                }
            }
        }
        return new IPCVoid();
    }
}
