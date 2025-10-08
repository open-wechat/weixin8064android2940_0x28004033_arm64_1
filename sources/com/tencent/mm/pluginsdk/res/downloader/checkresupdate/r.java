package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "kotlin.jvm.PlatformType", "<name for destructuring parameter 0>", "Lcom/tencent/mm/pluginsdk/res/downloader/checkresupdate/CheckResUpdateIPCUtils$QueryArgs;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class r<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final r f179335a = new r();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        CheckResUpdateIPCUtils$QueryArgs checkResUpdateIPCUtils$QueryArgs = (CheckResUpdateIPCUtils$QueryArgs) obj;
        return new IPCString(p.c().b(checkResUpdateIPCUtils$QueryArgs.f179231d, checkResUpdateIPCUtils$QueryArgs.f179232e));
    }
}
