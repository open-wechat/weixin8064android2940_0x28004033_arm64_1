package tl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public String f365373a = null;

    /* renamed from: b, reason: collision with root package name */
    public long f365374b = 0;

    /* renamed from: c, reason: collision with root package name */
    public String f365375c = null;

    /* renamed from: d, reason: collision with root package name */
    public final Map f365376d = new HashMap();

    public String toString() {
        Iterator it = ((HashMap) this.f365376d).keySet().iterator();
        String strSubstring = "";
        while (it.hasNext()) {
            strSubstring = strSubstring + ((Integer) it.next()) + ",";
        }
        if (strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        return String.format("NoticeInfo(%d){noticeID[%s], disasterTick[%d], content[%s], posistions[%s]}", Integer.valueOf(hashCode()), this.f365373a, Long.valueOf(this.f365374b), this.f365375c, strSubstring);
    }
}
