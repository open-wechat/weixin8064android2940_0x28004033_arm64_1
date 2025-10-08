package xl4;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes13.dex */
public abstract class b {
    public static String a(String str) {
        if (x8.K0(str) || str.length() == 0) {
            return str;
        }
        return Pattern.compile("&nbsp;", 2).matcher(Pattern.compile("<[^>]*>", 2).matcher(Pattern.compile("</p>", 2).matcher(Pattern.compile("<p [^>]*>", 2).matcher(Pattern.compile("<hr[^>]*>", 2).matcher(Pattern.compile("</wx-todo>", 2).matcher(Pattern.compile("</wx-li>", 2).matcher(Pattern.compile("<div>", 2).matcher(Pattern.compile("<br[^>]*>", 2).matcher(str).replaceAll("\n")).replaceAll("")).replaceAll("\n")).replaceAll("\n")).replaceAll("\n")).replaceAll("")).replaceAll("")).replaceAll("")).replaceAll(" ");
    }

    public static ArrayList b(String str) {
        if (x8.K0(str) || str.length() == 0) {
            return null;
        }
        String[] strArrSplit = Pattern.compile("\n", 2).matcher(Pattern.compile("<div></div>", 2).matcher(Pattern.compile("</object>", 2).matcher(Pattern.compile("<hr[^>]*>", 2).matcher(Pattern.compile("<object[^>]*>", 2).matcher(Pattern.compile("<head[^>]*></head>", 2).matcher(Pattern.compile("<div><object[^>]*></object></div>", 2).matcher(str).replaceAll("<object>")).replaceAll("")).replaceAll("#WNNoteNode#<ThisisNoteNodeObj>#WNNoteNode#")).replaceAll("#WNNoteNode#<ThisisNoteNodeHrObj>#WNNoteNode#")).replaceAll("")).replaceAll("")).replaceAll("").replaceAll("<br>", "<br/>").trim().split("#WNNoteNode#");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (str2.length() > 0) {
                String strReplace = str2.replace("</div>", "<div>");
                int iLastIndexOf = strReplace.endsWith("<div>") ? strReplace.lastIndexOf("<div>") : -1;
                if (iLastIndexOf > 0) {
                    strReplace = strReplace.substring(0, iLastIndexOf);
                }
                arrayList.add(strReplace.replace("<div><br/>", "<div>"));
            }
        }
        return arrayList;
    }
}
