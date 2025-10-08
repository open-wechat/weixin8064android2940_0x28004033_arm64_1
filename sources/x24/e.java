package x24;

import bv4.n0;
import ph5.c1;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f419535d;

    /* renamed from: e */
    public final /* synthetic */ i f419536e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, i iVar) {
        super(0);
        this.f419535d = str;
        this.f419536e = iVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // di5.a
    public Object invoke() {
        String str;
        String str2 = this.f419535d;
        switch (str2.hashCode()) {
            case -1495407460:
                if (str2.equals("find_friends_by_web")) {
                    str = "official_accounts";
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", c1.j(new oh5.l("add_friends_sessionid", this.f419536e.B3()), new oh5.l("view_id", str)), 33926);
                    break;
                }
                break;
            case -602428264:
                if (str2.equals("find_friends_by_ww")) {
                    str = "wecom_contacts";
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", c1.j(new oh5.l("add_friends_sessionid", this.f419536e.B3()), new oh5.l("view_id", str)), 33926);
                    break;
                }
                break;
            case -93358968:
                if (str2.equals("find_friends_by_other_way")) {
                    str = "mobile_contacts";
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", c1.j(new oh5.l("add_friends_sessionid", this.f419536e.B3()), new oh5.l("view_id", str)), 33926);
                    break;
                }
                break;
            case 78405957:
                if (str2.equals("find_friends_by_brand_service")) {
                    str = "service_account";
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", c1.j(new oh5.l("add_friends_sessionid", this.f419536e.B3()), new oh5.l("view_id", str)), 33926);
                    break;
                }
                break;
            case 1722743374:
                if (str2.equals("find_friends_by_radar")) {
                    str = "radar_add";
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", c1.j(new oh5.l("add_friends_sessionid", this.f419536e.B3()), new oh5.l("view_id", str)), 33926);
                    break;
                }
                break;
            case 1852491078:
                if (str2.equals("find_friends_by_qrcode")) {
                    str = "scan_friend_qr";
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", c1.j(new oh5.l("add_friends_sessionid", this.f419536e.B3()), new oh5.l("view_id", str)), 33926);
                    break;
                }
                break;
            case 2006131221:
                if (str2.equals("find_friends_create_pwdgroup")) {
                    str = "face2face_join_group";
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", c1.j(new oh5.l("add_friends_sessionid", this.f419536e.B3()), new oh5.l("view_id", str)), 33926);
                    break;
                }
                break;
        }
        return oh5.f0.f319900a;
    }
}
