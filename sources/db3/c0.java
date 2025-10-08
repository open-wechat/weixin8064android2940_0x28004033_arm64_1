package db3;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import ph5.n0;
import pp2.gb;
import wq4.i72;
import wq4.j72;
import wq4.rh4;

/* loaded from: classes9.dex */
public abstract class c0 {
    public static final String a(i72 songInfo, xa3.u uVar) {
        FinderObject finderObject;
        String nickname;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        StringBuilder sb6 = new StringBuilder("\n<MusicVideoStatusOpenParams>\n");
        sb6.append(c(songInfo));
        sb6.append('\n');
        if (uVar == null) {
            uVar = new xa3.u();
        }
        String string = songInfo.getString(8);
        int i16 = uVar.f421979p;
        rh4 rh4Var = null;
        rh4Var = null;
        rh4Var = null;
        rh4Var = null;
        str = null;
        str = null;
        String str = null;
        rh4Var = null;
        if (i16 == 1) {
            Long l16 = uVar.f421966c;
            String str2 = uVar.f421967d;
            if (l16 != null && str2 != null) {
                long jLongValue = l16.longValue();
                if (jLongValue != 0) {
                    rh4Var = new rh4();
                    rh4Var.set(0, ah0.v.t(jLongValue));
                    rh4Var.set(1, str2);
                    String str3 = uVar.f421968e;
                    if (str3 != null) {
                        string = str3;
                    }
                    rh4Var.set(2, string);
                    rh4Var.set(3, uVar.f421969f);
                }
            }
        } else if (i16 == 4 && (finderObject = uVar.f421983t) != null) {
            rh4 rh4Var2 = new rh4();
            rh4Var2.set(0, ah0.v.t(finderObject.getId()));
            rh4Var2.set(1, finderObject.getObjectNonceId());
            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
            if (objectDesc != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) n0.X(media)) != null) {
                str = finderMedia.getThumbUrl() + finderMedia.getThumb_url_token();
            }
            rh4Var2.set(2, str);
            FinderContact contact = finderObject.getContact();
            if (contact == null || (nickname = contact.getNickname()) == null) {
                nickname = "";
            }
            rh4Var2.set(3, nickname);
            rh4Var = rh4Var2;
        }
        if (rh4Var == null) {
            rh4Var = new rh4();
        }
        String strA = gb.a(rh4Var);
        kotlin.jvm.internal.o.f(strA, "makeContent(...)");
        sb6.append(strA);
        sb6.append("\n</MusicVideoStatusOpenParams>");
        return wk5.b0.b(sb6.toString());
    }

    public static final String b(Object obj) {
        String string;
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        String strP = x8.p(string);
        kotlin.jvm.internal.o.f(strP, "escapeStringForXml(...)");
        return strP;
    }

    public static final String c(i72 i72Var) {
        kotlin.jvm.internal.o.g(i72Var, "<this>");
        StringBuilder sb6 = new StringBuilder("<FinderMVSongInfo>\n    <songName>");
        sb6.append(b(i72Var.getString(0)));
        sb6.append("</songName>\n    <singer>");
        sb6.append(b(i72Var.getString(1)));
        sb6.append("</singer>\n    <musicDataUrl>");
        sb6.append(b(i72Var.getString(2)));
        sb6.append("</musicDataUrl>\n    <musicAppId>");
        sb6.append(b(i72Var.getString(3)));
        sb6.append("</musicAppId>\n    <musicWebUrl>");
        sb6.append(b(i72Var.getString(4)));
        sb6.append("</musicWebUrl>\n    <songId>");
        sb6.append(b(i72Var.getString(5)));
        sb6.append("</songId>\n    <lyric>");
        sb6.append(b(i72Var.getString(6)));
        sb6.append("</lyric>\n    <albumName>");
        sb6.append(b(i72Var.getString(7)));
        sb6.append("</albumName>\n    <albumUrl>");
        sb6.append(b(i72Var.getString(8)));
        sb6.append("</albumUrl>\n    <genre>");
        sb6.append(b(i72Var.getString(9)));
        sb6.append("</genre>\n    <publicTime>");
        sb6.append(b(i72Var.getString(10)));
        sb6.append("</publicTime>\n    <publicTimeS>");
        sb6.append(b(Long.valueOf(i72Var.getLong(11))));
        sb6.append("</publicTimeS>\n    <extraInfo>");
        sb6.append(b(i72Var.getString(12)));
        sb6.append("</extraInfo>\n    <identification>");
        sb6.append(b(i72Var.getString(13)));
        sb6.append("</identification>\n    <duration>");
        sb6.append(i72Var.getInteger(14));
        sb6.append("</duration>\n    <musicOperationUrl>");
        j72 j72Var = (j72) i72Var.getCustom(17);
        sb6.append(b(j72Var != null ? j72Var.getString(0) : null));
        sb6.append("</musicOperationUrl>\n    <mid>");
        sb6.append(b(i72Var.getString(18)));
        sb6.append("</mid>\n</FinderMVSongInfo>\n");
        return wk5.b0.b(sb6.toString());
    }
}
