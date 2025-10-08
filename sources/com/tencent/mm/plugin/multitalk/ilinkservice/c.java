package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.mm.R;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.modeltalkroom.VideoGroupMember;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import tw4.u7;
import wq4.j40;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a */
    public final com.tencent.mm.plugin.multitalk.model.v0 f140713a;

    /* renamed from: b */
    public final Map f140714b = new ConcurrentHashMap();

    public c(com.tencent.mm.plugin.multitalk.model.v0 v0Var) {
        this.f140713a = null;
        this.f140713a = v0Var;
    }

    public final MultiTalkGroup a(c0 c0Var) {
        MultiTalkGroup multiTalkGroup = new MultiTalkGroup();
        multiTalkGroup.f67483e = "" + c0Var.f140717b;
        String str = c0Var.f140719d;
        multiTalkGroup.f67484f = str;
        String str2 = c0Var.f140721f;
        multiTalkGroup.f67486h = str2 != null ? str2 : "";
        multiTalkGroup.f67482d = str;
        ArrayList arrayList = c0Var.f140720e;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                w wVar = (w) it.next();
                MultiTalkGroupMember multiTalkGroupMember = new MultiTalkGroupMember();
                multiTalkGroupMember.f67488d = wVar.f141041c;
                multiTalkGroupMember.f67489e = wVar.f141042d;
                multiTalkGroupMember.f67491g = 0;
                multiTalkGroupMember.f67490f = 20;
                int i16 = wVar.f141043e;
                if (i16 == 1) {
                    multiTalkGroupMember.f67490f = 10;
                }
                if (i16 == 2 || i16 == 3) {
                    multiTalkGroupMember.f67490f = 1;
                }
                multiTalkGroupMember.f67492h = (int) 0;
                multiTalkGroup.f67487i.add(multiTalkGroupMember);
            }
        }
        return multiTalkGroup;
    }

    public void b(c0 c0Var) {
        com.tencent.mm.sdk.platformtools.x3.h(new d(this, c0Var));
    }

    public void c(int i16, String str, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.x3.h(new m(this, i16, str, bArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x010c A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:208:0x00af, B:210:0x00b8, B:212:0x00cb, B:214:0x00cf, B:218:0x00f6, B:220:0x00ff, B:222:0x0118, B:224:0x011c, B:256:0x01d3, B:259:0x01df, B:260:0x01fc, B:262:0x0202, B:264:0x0214, B:265:0x022b, B:267:0x0236, B:269:0x024b, B:271:0x0253, B:273:0x025e, B:276:0x0277, B:278:0x027d, B:281:0x0289, B:282:0x0291, B:283:0x0299, B:272:0x025b, B:274:0x026a, B:286:0x02a9, B:287:0x02c7, B:289:0x02cd, B:291:0x02dd, B:292:0x02f4, B:293:0x02fd, B:295:0x0312, B:300:0x0322, B:302:0x0330, B:306:0x0344, B:307:0x034b, B:309:0x0353, B:311:0x035e, B:313:0x0375, B:310:0x035b, B:298:0x031c, B:312:0x036a, B:227:0x0126, B:232:0x013c, B:234:0x014a, B:239:0x015f, B:242:0x016a, B:244:0x018d, B:246:0x0193, B:247:0x0196, B:249:0x01a5, B:251:0x01b0, B:253:0x01bd, B:255:0x01c6, B:250:0x01ad, B:230:0x0136, B:221:0x010c), top: B:321:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0136 A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:208:0x00af, B:210:0x00b8, B:212:0x00cb, B:214:0x00cf, B:218:0x00f6, B:220:0x00ff, B:222:0x0118, B:224:0x011c, B:256:0x01d3, B:259:0x01df, B:260:0x01fc, B:262:0x0202, B:264:0x0214, B:265:0x022b, B:267:0x0236, B:269:0x024b, B:271:0x0253, B:273:0x025e, B:276:0x0277, B:278:0x027d, B:281:0x0289, B:282:0x0291, B:283:0x0299, B:272:0x025b, B:274:0x026a, B:286:0x02a9, B:287:0x02c7, B:289:0x02cd, B:291:0x02dd, B:292:0x02f4, B:293:0x02fd, B:295:0x0312, B:300:0x0322, B:302:0x0330, B:306:0x0344, B:307:0x034b, B:309:0x0353, B:311:0x035e, B:313:0x0375, B:310:0x035b, B:298:0x031c, B:312:0x036a, B:227:0x0126, B:232:0x013c, B:234:0x014a, B:239:0x015f, B:242:0x016a, B:244:0x018d, B:246:0x0193, B:247:0x0196, B:249:0x01a5, B:251:0x01b0, B:253:0x01bd, B:255:0x01c6, B:250:0x01ad, B:230:0x0136, B:221:0x010c), top: B:321:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x013c A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:208:0x00af, B:210:0x00b8, B:212:0x00cb, B:214:0x00cf, B:218:0x00f6, B:220:0x00ff, B:222:0x0118, B:224:0x011c, B:256:0x01d3, B:259:0x01df, B:260:0x01fc, B:262:0x0202, B:264:0x0214, B:265:0x022b, B:267:0x0236, B:269:0x024b, B:271:0x0253, B:273:0x025e, B:276:0x0277, B:278:0x027d, B:281:0x0289, B:282:0x0291, B:283:0x0299, B:272:0x025b, B:274:0x026a, B:286:0x02a9, B:287:0x02c7, B:289:0x02cd, B:291:0x02dd, B:292:0x02f4, B:293:0x02fd, B:295:0x0312, B:300:0x0322, B:302:0x0330, B:306:0x0344, B:307:0x034b, B:309:0x0353, B:311:0x035e, B:313:0x0375, B:310:0x035b, B:298:0x031c, B:312:0x036a, B:227:0x0126, B:232:0x013c, B:234:0x014a, B:239:0x015f, B:242:0x016a, B:244:0x018d, B:246:0x0193, B:247:0x0196, B:249:0x01a5, B:251:0x01b0, B:253:0x01bd, B:255:0x01c6, B:250:0x01ad, B:230:0x0136, B:221:0x010c), top: B:321:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x015f A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:208:0x00af, B:210:0x00b8, B:212:0x00cb, B:214:0x00cf, B:218:0x00f6, B:220:0x00ff, B:222:0x0118, B:224:0x011c, B:256:0x01d3, B:259:0x01df, B:260:0x01fc, B:262:0x0202, B:264:0x0214, B:265:0x022b, B:267:0x0236, B:269:0x024b, B:271:0x0253, B:273:0x025e, B:276:0x0277, B:278:0x027d, B:281:0x0289, B:282:0x0291, B:283:0x0299, B:272:0x025b, B:274:0x026a, B:286:0x02a9, B:287:0x02c7, B:289:0x02cd, B:291:0x02dd, B:292:0x02f4, B:293:0x02fd, B:295:0x0312, B:300:0x0322, B:302:0x0330, B:306:0x0344, B:307:0x034b, B:309:0x0353, B:311:0x035e, B:313:0x0375, B:310:0x035b, B:298:0x031c, B:312:0x036a, B:227:0x0126, B:232:0x013c, B:234:0x014a, B:239:0x015f, B:242:0x016a, B:244:0x018d, B:246:0x0193, B:247:0x0196, B:249:0x01a5, B:251:0x01b0, B:253:0x01bd, B:255:0x01c6, B:250:0x01ad, B:230:0x0136, B:221:0x010c), top: B:321:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x018d A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:208:0x00af, B:210:0x00b8, B:212:0x00cb, B:214:0x00cf, B:218:0x00f6, B:220:0x00ff, B:222:0x0118, B:224:0x011c, B:256:0x01d3, B:259:0x01df, B:260:0x01fc, B:262:0x0202, B:264:0x0214, B:265:0x022b, B:267:0x0236, B:269:0x024b, B:271:0x0253, B:273:0x025e, B:276:0x0277, B:278:0x027d, B:281:0x0289, B:282:0x0291, B:283:0x0299, B:272:0x025b, B:274:0x026a, B:286:0x02a9, B:287:0x02c7, B:289:0x02cd, B:291:0x02dd, B:292:0x02f4, B:293:0x02fd, B:295:0x0312, B:300:0x0322, B:302:0x0330, B:306:0x0344, B:307:0x034b, B:309:0x0353, B:311:0x035e, B:313:0x0375, B:310:0x035b, B:298:0x031c, B:312:0x036a, B:227:0x0126, B:232:0x013c, B:234:0x014a, B:239:0x015f, B:242:0x016a, B:244:0x018d, B:246:0x0193, B:247:0x0196, B:249:0x01a5, B:251:0x01b0, B:253:0x01bd, B:255:0x01c6, B:250:0x01ad, B:230:0x0136, B:221:0x010c), top: B:321:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x01a5 A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:208:0x00af, B:210:0x00b8, B:212:0x00cb, B:214:0x00cf, B:218:0x00f6, B:220:0x00ff, B:222:0x0118, B:224:0x011c, B:256:0x01d3, B:259:0x01df, B:260:0x01fc, B:262:0x0202, B:264:0x0214, B:265:0x022b, B:267:0x0236, B:269:0x024b, B:271:0x0253, B:273:0x025e, B:276:0x0277, B:278:0x027d, B:281:0x0289, B:282:0x0291, B:283:0x0299, B:272:0x025b, B:274:0x026a, B:286:0x02a9, B:287:0x02c7, B:289:0x02cd, B:291:0x02dd, B:292:0x02f4, B:293:0x02fd, B:295:0x0312, B:300:0x0322, B:302:0x0330, B:306:0x0344, B:307:0x034b, B:309:0x0353, B:311:0x035e, B:313:0x0375, B:310:0x035b, B:298:0x031c, B:312:0x036a, B:227:0x0126, B:232:0x013c, B:234:0x014a, B:239:0x015f, B:242:0x016a, B:244:0x018d, B:246:0x0193, B:247:0x0196, B:249:0x01a5, B:251:0x01b0, B:253:0x01bd, B:255:0x01c6, B:250:0x01ad, B:230:0x0136, B:221:0x010c), top: B:321:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01ad A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:208:0x00af, B:210:0x00b8, B:212:0x00cb, B:214:0x00cf, B:218:0x00f6, B:220:0x00ff, B:222:0x0118, B:224:0x011c, B:256:0x01d3, B:259:0x01df, B:260:0x01fc, B:262:0x0202, B:264:0x0214, B:265:0x022b, B:267:0x0236, B:269:0x024b, B:271:0x0253, B:273:0x025e, B:276:0x0277, B:278:0x027d, B:281:0x0289, B:282:0x0291, B:283:0x0299, B:272:0x025b, B:274:0x026a, B:286:0x02a9, B:287:0x02c7, B:289:0x02cd, B:291:0x02dd, B:292:0x02f4, B:293:0x02fd, B:295:0x0312, B:300:0x0322, B:302:0x0330, B:306:0x0344, B:307:0x034b, B:309:0x0353, B:311:0x035e, B:313:0x0375, B:310:0x035b, B:298:0x031c, B:312:0x036a, B:227:0x0126, B:232:0x013c, B:234:0x014a, B:239:0x015f, B:242:0x016a, B:244:0x018d, B:246:0x0193, B:247:0x0196, B:249:0x01a5, B:251:0x01b0, B:253:0x01bd, B:255:0x01c6, B:250:0x01ad, B:230:0x0136, B:221:0x010c), top: B:321:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01bd A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:208:0x00af, B:210:0x00b8, B:212:0x00cb, B:214:0x00cf, B:218:0x00f6, B:220:0x00ff, B:222:0x0118, B:224:0x011c, B:256:0x01d3, B:259:0x01df, B:260:0x01fc, B:262:0x0202, B:264:0x0214, B:265:0x022b, B:267:0x0236, B:269:0x024b, B:271:0x0253, B:273:0x025e, B:276:0x0277, B:278:0x027d, B:281:0x0289, B:282:0x0291, B:283:0x0299, B:272:0x025b, B:274:0x026a, B:286:0x02a9, B:287:0x02c7, B:289:0x02cd, B:291:0x02dd, B:292:0x02f4, B:293:0x02fd, B:295:0x0312, B:300:0x0322, B:302:0x0330, B:306:0x0344, B:307:0x034b, B:309:0x0353, B:311:0x035e, B:313:0x0375, B:310:0x035b, B:298:0x031c, B:312:0x036a, B:227:0x0126, B:232:0x013c, B:234:0x014a, B:239:0x015f, B:242:0x016a, B:244:0x018d, B:246:0x0193, B:247:0x0196, B:249:0x01a5, B:251:0x01b0, B:253:0x01bd, B:255:0x01c6, B:250:0x01ad, B:230:0x0136, B:221:0x010c), top: B:321:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x01df A[Catch: Exception -> 0x0167, TRY_ENTER, TryCatch #1 {Exception -> 0x0167, blocks: (B:208:0x00af, B:210:0x00b8, B:212:0x00cb, B:214:0x00cf, B:218:0x00f6, B:220:0x00ff, B:222:0x0118, B:224:0x011c, B:256:0x01d3, B:259:0x01df, B:260:0x01fc, B:262:0x0202, B:264:0x0214, B:265:0x022b, B:267:0x0236, B:269:0x024b, B:271:0x0253, B:273:0x025e, B:276:0x0277, B:278:0x027d, B:281:0x0289, B:282:0x0291, B:283:0x0299, B:272:0x025b, B:274:0x026a, B:286:0x02a9, B:287:0x02c7, B:289:0x02cd, B:291:0x02dd, B:292:0x02f4, B:293:0x02fd, B:295:0x0312, B:300:0x0322, B:302:0x0330, B:306:0x0344, B:307:0x034b, B:309:0x0353, B:311:0x035e, B:313:0x0375, B:310:0x035b, B:298:0x031c, B:312:0x036a, B:227:0x0126, B:232:0x013c, B:234:0x014a, B:239:0x015f, B:242:0x016a, B:244:0x018d, B:246:0x0193, B:247:0x0196, B:249:0x01a5, B:251:0x01b0, B:253:0x01bd, B:255:0x01c6, B:250:0x01ad, B:230:0x0136, B:221:0x010c), top: B:321:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:334:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(wq4.zm6 r22) {
        /*
            Method dump skipped, instructions count: 926
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ilinkservice.c.d(wq4.zm6):void");
    }

    public void e(c0 c0Var, LinkedList linkedList) {
        if (this.f140713a != null) {
            ArrayList arrayList = new ArrayList();
            if (linkedList != null && linkedList.size() > 0) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    j40 j40Var = (j40) it.next();
                    String strD = c0Var.d(j40Var.f402072d);
                    if (strD == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "onVideoGroupMemberChange: mid:%d NOT exist!!!", Integer.valueOf(j40Var.f402072d));
                    } else {
                        VideoGroupMember videoGroupMember = new VideoGroupMember();
                        int i16 = j40Var.f402072d;
                        videoGroupMember.f67494d = i16;
                        videoGroupMember.f67496f = i16;
                        videoGroupMember.f67497g = 1;
                        int i17 = j40Var.f402073e;
                        if ((i17 & 2) != 0) {
                            videoGroupMember.f67497g = 3;
                        }
                        videoGroupMember.f67495e = strD;
                        videoGroupMember.f67498h = 100;
                        if ((i17 & 4) != 0) {
                            videoGroupMember.f67498h = 101;
                        } else if ((i17 & 8) != 0) {
                            videoGroupMember.f67498h = 102;
                        } else {
                            videoGroupMember.f67498h = 104;
                        }
                        arrayList.add(videoGroupMember);
                        c0Var.g(j40Var.f402072d, videoGroupMember.f67498h);
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.x3.h(new f(this, arrayList));
        }
    }

    public void f(LinkedList linkedList) {
        StringBuilder sb6 = new StringBuilder();
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str = (String) linkedList.getFirst();
        ((o53.a) u0Var).getClass();
        sb6.append(nt0.x1.c(str));
        for (String str2 : linkedList.subList(1, linkedList.size())) {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(str2);
            sb6.append("\u3001");
            sb6.append(strC);
        }
        final String str3 = String.format(com.tencent.mm.sdk.platformtools.a3.j(R.string.lo4), sb6);
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.multitalk.ilinkservice.c$$a
            @Override // java.lang.Runnable
            public final void run() {
                u7.j(com.tencent.mm.sdk.platformtools.a3.f181960a, str3);
            }
        });
    }
}
