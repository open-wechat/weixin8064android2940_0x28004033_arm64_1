package f73;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.eclipsesource.mmv8.Platform;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.Arrays;
import sf2.j5;
import wq4.q04;
import wq4.v72;

/* loaded from: classes13.dex */
public final class t extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226556d;

    public t(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226556d = finderStreamMonitorView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        DataBuffer dataBuffer = this.f226556d.f140662h;
        if (dataBuffer != null) {
            return dataBuffer.getTotalSize();
        }
        kotlin.jvm.internal.o.o("data");
        throw null;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        DataBuffer dataBuffer = this.f226556d.f140662h;
        if (dataBuffer == null) {
            kotlin.jvm.internal.o.o("data");
            throw null;
        }
        j5 j5Var = (j5) ph5.n0.Y(dataBuffer, i16);
        if (j5Var != null) {
            return j5Var.getItemId();
        }
        return 0L;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        int i17;
        CharSequence charSequenceSubSequence;
        int i18;
        int i19;
        String str;
        long j16;
        String str2;
        String str3;
        long j17;
        String str4;
        String str5;
        FinderStreamMonitorView finderStreamMonitorView;
        j5 j5Var;
        long j18;
        q qVar;
        FinderStreamMonitorView finderStreamMonitorView2;
        String string;
        TextView textView;
        CharSequence charSequenceSubSequence2;
        int i26;
        FinderStreamMonitorView finderStreamMonitorView3;
        int i27;
        boolean zIsLongVideo;
        String str6;
        String str7;
        String strConcat;
        r rVar;
        String str8;
        String strConcat2;
        r rVar2;
        String str9;
        r rVar3;
        r rVar4;
        v72 v72Var;
        v72 v72Var2;
        u holder = (u) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderStreamMonitorView finderStreamMonitorView4 = this.f226556d;
        DataBuffer dataBuffer = finderStreamMonitorView4.f140662h;
        if (dataBuffer == null) {
            kotlin.jvm.internal.o.o("data");
            throw null;
        }
        j5 j5Var2 = (j5) ph5.n0.Y(dataBuffer, i16);
        TextView textView2 = holder.f226563d;
        if (j5Var2 == null) {
            textView2.setText(Platform.UNKNOWN);
            return;
        }
        String strT = ah0.v.t(j5Var2.getItemId());
        String string2 = strT.subSequence(Math.max(0, strT.length() - 4), strT.length()).toString();
        q04 q04VarC = FinderStreamMonitorView.c(finderStreamMonitorView4, j5Var2);
        String string3 = q04VarC.getString(9);
        if (string3 == null || string3.length() == 0) {
            textView2.setText("unknown feedType(" + j5Var2.h() + ')');
            return;
        }
        textView2.setOnLongClickListener(new s(holder, finderStreamMonitorView4));
        String string4 = q04VarC.getString(9);
        if (string4 == null) {
            string4 = "";
        }
        q qVar2 = (q) finderStreamMonitorView4.f140669r.get(string4);
        if (finderStreamMonitorView4.f140661g) {
            j5Var2.getItemId();
            String string5 = q04VarC.getString(9);
            if (string5 != null) {
                String string6 = q04VarC.getString(9);
                int length = string6 != null ? string6.length() : 0;
                charSequenceSubSequence2 = string5.subSequence(0, 5 > length ? length : 5);
            } else {
                charSequenceSubSequence2 = null;
            }
            String strValueOf = String.valueOf(charSequenceSubSequence2);
            int integer = q04VarC.getInteger(2);
            int i28 = qVar2 != null ? qVar2.f226508b : 0;
            if (qVar2 != null) {
                i26 = qVar2.f226509c;
                if (i26 == 0) {
                    i26 = qVar2.f226508b;
                }
            } else {
                i26 = 0;
            }
            Math.max(i28, i26);
            String str10 = qVar2 != null ? qVar2.f226511e : null;
            long itemId = j5Var2.getItemId();
            String strB = FinderStreamMonitorView.b(finderStreamMonitorView4, j5Var2);
            if (j5Var2 instanceof BaseFinderFeed) {
                zIsLongVideo = ((BaseFinderFeed) j5Var2).getFeedObject().isLongVideo();
                finderStreamMonitorView3 = finderStreamMonitorView4;
                i27 = 3;
            } else {
                finderStreamMonitorView3 = finderStreamMonitorView4;
                i27 = 3;
                zIsLongVideo = false;
            }
            int integer2 = q04VarC.getInteger(i27);
            StringBuilder sb6 = new StringBuilder();
            if (itemId != 0) {
                sb6.append("> ");
            }
            if (zIsLongVideo) {
                sb6.append(i16 + "-[\u957f\u89c6\u9891-#" + string2 + "] ");
            } else if (integer == 4) {
                sb6.append(i16 + "-[\u89c6\u9891-#" + string2 + "] ");
            } else if (integer == 2) {
                sb6.append(i16 + "-[\u56fe\u7247-#" + string2 + "] ");
                if (qVar2 != null) {
                    qVar2.f226515i = r.f226525e;
                }
                if (qVar2 != null) {
                    qVar2.f226516j = r.f226531n;
                }
            } else if (integer == 9) {
                sb6.append(i16 + "-[\u76f4\u64ad-#" + string2 + "] ");
                if (qVar2 != null) {
                    qVar2.f226515i = r.f226525e;
                }
                if (qVar2 != null) {
                    qVar2.f226516j = r.f226531n;
                }
            } else {
                sb6.append("[?-" + i16 + '#' + string2 + "] ");
            }
            sb6.append(strValueOf.concat(" "));
            if (str10 != null) {
                sb6.append(str10);
            }
            zi2.l lVarQd = ((w6) bv4.n0.c(w6.class)).Qd();
            oh5.o oVar = (oh5.o) lVarQd.f445045r.get(qVar2 != null ? qVar2.f226521o : null);
            int iLongValue = oVar != null ? (int) ((Number) oVar.f319917f).longValue() : 0;
            String str11 = qVar2 != null ? qVar2.f226521o : null;
            rj.l lVar = lVarQd.f445045r;
            oh5.o oVar2 = (oh5.o) lVar.get(str11);
            int integer3 = (oVar2 == null || (v72Var2 = (v72) oVar2.f319915d) == null) ? 0 : v72Var2.getInteger(2);
            oh5.o oVar3 = (oh5.o) lVar.get(qVar2 != null ? qVar2.f226521o : null);
            if (oVar3 != null && (v72Var = (v72) oVar3.f319915d) != null) {
                v72Var.getInteger(1);
            }
            sb6.append(" " + strB + " PBitRate:" + integer3 + '/' + iLongValue + "Bps");
            if (qVar2 == null || (rVar4 = qVar2.f226515i) == r.f226525e || rVar4 == r.f226530m) {
                str6 = "\u672a\u542f\u52a8";
                if (qVar2 == null || (rVar = qVar2.f226515i) == null || (str7 = rVar.f226539d) == null) {
                    r rVar5 = r.f226525e;
                    str7 = str6;
                }
                strConcat = "\u4e0b\u8f7d\u5668\uff1a".concat(str7);
            } else {
                StringBuilder sb7 = new StringBuilder();
                str6 = "\u672a\u542f\u52a8";
                String str12 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(integer2 * ((qVar2.f226519m * 1.0f) / qVar2.f226520n))}, 1));
                kotlin.jvm.internal.o.f(str12, "format(...)");
                sb7.append(str12);
                sb7.append('/');
                sb7.append(integer2);
                sb7.append('\u79d2');
                String string7 = sb7.toString();
                StringBuilder sb8 = new StringBuilder("\u4e0b\u8f7d\u5668:");
                String str13 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((qVar2.f226519m * 100.0f) / qVar2.f226520n)}, 1));
                kotlin.jvm.internal.o.f(str13, "format(...)");
                sb8.append(str13);
                sb8.append("%  ");
                sb8.append(x8.e0(qVar2.f226519m));
                sb8.append('/');
                sb8.append(x8.e0(qVar2.f226520n));
                sb8.append(' ');
                sb8.append(string7);
                sb8.append(' ');
                sb8.append(qVar2.f226515i.f226539d);
                strConcat = sb8.toString();
            }
            if (qVar2 == null || (rVar3 = qVar2.f226516j) == r.f226531n || rVar3 == r.f226537t || rVar3 == r.f226532o || rVar3 == r.f226533p) {
                if (qVar2 == null || (rVar2 = qVar2.f226516j) == null || (str9 = rVar2.f226539d) == null) {
                    r rVar6 = r.f226525e;
                    str8 = str6;
                } else {
                    str8 = str9;
                }
                strConcat2 = "\u64ad\u653e\u5668\uff1a".concat(str8);
            } else {
                StringBuilder sb9 = new StringBuilder("\u64ad\u653e\u5668: ");
                String str14 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((qVar2.f226517k * 100.0f) / qVar2.f226518l)}, 1));
                kotlin.jvm.internal.o.f(str14, "format(...)");
                sb9.append(str14);
                sb9.append("%  ");
                sb9.append(qVar2.f226517k);
                sb9.append('/');
                sb9.append(qVar2.f226518l);
                sb9.append("\u79d2 ");
                sb9.append(qVar2.f226516j.f226539d);
                strConcat2 = sb9.toString();
            }
            sb6.append(APLogFileUtil.SEPARATOR_LINE);
            sb6.append(strConcat);
            sb6.append(APLogFileUtil.SEPARATOR_LINE);
            sb6.append(strConcat2);
            String string8 = sb6.toString();
            kotlin.jvm.internal.o.f(string8, "toString(...)");
            qVar = qVar2;
            j5Var = j5Var2;
            textView = textView2;
            string = string8;
            finderStreamMonitorView2 = finderStreamMonitorView3;
        } else {
            long itemId2 = j5Var2.getItemId();
            String string9 = q04VarC.getString(9);
            if (string9 != null) {
                String string10 = q04VarC.getString(9);
                int length2 = string10 != null ? string10.length() : 0;
                int i29 = 5 > length2 ? length2 : 5;
                i17 = 0;
                charSequenceSubSequence = string9.subSequence(0, i29);
            } else {
                i17 = 0;
                charSequenceSubSequence = null;
            }
            String strValueOf2 = String.valueOf(charSequenceSubSequence);
            int integer4 = q04VarC.getInteger(2);
            int i36 = qVar2 != null ? qVar2.f226508b : i17;
            if (qVar2 != null) {
                i18 = qVar2.f226509c;
                if (i18 == 0) {
                    i18 = qVar2.f226508b;
                }
            } else {
                i18 = 0;
            }
            int iMax = Math.max(i36, i18);
            if (qVar2 != null) {
                i19 = qVar2.f226509c;
                if (i19 == 0) {
                    i19 = qVar2.f226508b;
                }
            } else {
                i19 = 0;
            }
            if (qVar2 != null) {
                str = "> ";
                j16 = qVar2.f226507a;
            } else {
                str = "> ";
                j16 = 0;
            }
            if (qVar2 != null) {
                str2 = "toString(...)";
                str3 = qVar2.f226511e;
            } else {
                str2 = "toString(...)";
                str3 = null;
            }
            if (qVar2 != null) {
                j17 = itemId2;
                str4 = qVar2.f226512f;
            } else {
                j17 = itemId2;
                str4 = null;
            }
            int i37 = qVar2 != null ? qVar2.f226513g : 0;
            long itemId3 = j5Var2.getItemId();
            int i38 = i37;
            long j19 = j16;
            String strB2 = FinderStreamMonitorView.b(finderStreamMonitorView4, j5Var2);
            boolean zIsLongVideo2 = j5Var2 instanceof BaseFinderFeed ? ((BaseFinderFeed) j5Var2).getFeedObject().isLongVideo() : false;
            if (qVar2 != null) {
                str5 = str4;
                finderStreamMonitorView = finderStreamMonitorView4;
                j18 = qVar2.f226514h;
                j5Var = j5Var2;
            } else {
                str5 = str4;
                finderStreamMonitorView = finderStreamMonitorView4;
                j5Var = j5Var2;
                j18 = 0;
            }
            StringBuilder sb10 = new StringBuilder();
            if (itemId3 != 0) {
                qVar = qVar2;
                sb10.append(str);
            } else {
                qVar = qVar2;
            }
            if (zIsLongVideo2) {
                sb10.append("[LV-" + i16 + '#' + string2 + "] ");
            } else if (integer4 == 4) {
                sb10.append("[V-" + i16 + '#' + string2 + "] ");
            } else if (integer4 == 2) {
                sb10.append("[P-" + i16 + '#' + string2 + "] ");
            } else if (integer4 == 9) {
                sb10.append("[L-" + i16 + '#' + string2 + "] ");
            } else {
                sb10.append("[?-" + i16 + '#' + string2 + "] ");
            }
            sb10.append(strValueOf2.concat(" "));
            finderStreamMonitorView2 = finderStreamMonitorView;
            boolean z16 = finderStreamMonitorView2.f140660f;
            if (z16 && str3 != null) {
                sb10.append(str3);
            }
            if (!z16 && str5 != null) {
                sb10.append(" ".concat(str5));
            }
            if (integer4 == 4) {
                sb10.append(" " + iMax + "% (" + i19 + "%:" + x8.e0(j19) + ") ");
                if (j18 > 0) {
                    sb10.append("tc:" + j18);
                }
            } else {
                sb10.append("size=" + x8.e0(i38));
            }
            sb10.append(" ".concat(strB2));
            if (finderStreamMonitorView2.f140668q.contains(Long.valueOf(j17))) {
                sb10.append(" (preload)");
            }
            string = sb10.toString();
            kotlin.jvm.internal.o.f(string, str2);
            textView = textView2;
        }
        textView.setText(string);
        int i39 = qVar != null ? qVar.f226510d : 0;
        if (finderStreamMonitorView2.f140664m == j5Var.getItemId()) {
            textView.setTextColor(finderStreamMonitorView2.getContext().getResources().getColor(R.color.f35373ac));
            return;
        }
        if (i39 == 2) {
            textView.setTextColor(finderStreamMonitorView2.getContext().getResources().getColor(R.color.f35394ao));
        } else if (i39 == 3) {
            textView.setTextColor(finderStreamMonitorView2.getContext().getResources().getColor(R.color.f35362a2));
        } else {
            textView.setTextColor(finderStreamMonitorView2.getContext().getResources().getColor(R.color.f35393an));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup p06, int i16) {
        kotlin.jvm.internal.o.g(p06, "p0");
        View viewInflate = LayoutInflater.from(p06.getContext()).inflate(R.layout.cyg, p06, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new u(viewInflate);
    }
}
