package com.tencent.mm.plugin.bbom;

import bo.e;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import vc5.g;

/* loaded from: classes10.dex */
public class PostSyncTaskDeprecatedListener extends IListener<PostSyncTaskEvent> {
    public PostSyncTaskDeprecatedListener() {
        super(b0.f50648d);
        this.__eventId = -790196534;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        g.c("MicroMsg.PostSyncTaskDeprecatedListener", "doPostSyncTask post");
        e.a("PostSyncTaskDeprecatedListener", new Runnable() { // from class: ti1.s1$$a
            @Override // java.lang.Runnable
            public final void run() throws ClassNotFoundException {
                this.f364741d.d();
                vc5.g.c("MicroMsg.PostSyncTaskDeprecatedListener", "doPostSyncTask done");
            }
        });
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x058a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0c03  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018c A[Catch: all -> 0x0c78, TryCatch #1 {, blocks: (B:40:0x0140, B:42:0x0144, B:45:0x014a, B:46:0x0162, B:48:0x0168, B:59:0x0183, B:64:0x0192, B:66:0x019c, B:69:0x01a7, B:71:0x01b1, B:72:0x01b4, B:60:0x0186, B:61:0x0189, B:62:0x018c, B:63:0x018e, B:75:0x01bc, B:122:0x036a), top: B:460:0x0140 }] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 3195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.bbom.PostSyncTaskDeprecatedListener.d():void");
    }
}
