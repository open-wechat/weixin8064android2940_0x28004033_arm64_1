package ti4;

import android.webkit.ConsoleMessage;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.s0;

/* loaded from: classes6.dex */
public class q extends s0 {
    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        String strName;
        ConsoleMessage.MessageLevel messageLevel;
        Object[] objArr = new Object[4];
        objArr[0] = consoleMessage != null ? Integer.valueOf(consoleMessage.lineNumber()) : null;
        if (consoleMessage == null || (messageLevel = consoleMessage.messageLevel()) == null || (strName = messageLevel.name()) == null) {
            strName = "";
        }
        objArr[1] = strName;
        objArr[2] = consoleMessage != null ? consoleMessage.message() : null;
        objArr[3] = consoleMessage != null ? consoleMessage.sourceId() : null;
        m2.j("MicroMsg.WebSearch.WebSearchChromeClient", "onConsoleMessage %d %s %s %s", objArr);
        return false;
    }
}
