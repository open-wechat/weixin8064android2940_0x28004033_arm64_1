package o93;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.o1;
import w90.e;
import x90.x;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f317424a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final Set f317425b = o1.a("com.tencent.mm.plugin.finder.feed.ui.FinderNewStyleTimelineUI");

    public final int a(int i16) {
        if (i16 == 1) {
            return R.raw.biz_mini_program_circle_regular;
        }
        if (i16 == 2) {
            return R.raw.link_regular;
        }
        if (i16 == 3) {
            return R.raw.favorites_regular;
        }
        if (i16 == 4) {
            return R.raw.folder_regular;
        }
        if (i16 == 8) {
            return R.raw.news_regular;
        }
        if (i16 == 29) {
            return R.raw.ask_regular;
        }
        if (i16 == 30) {
            return R.raw.search_regular;
        }
        switch (i16) {
            case 22:
            case 25:
                return R.raw.channels_regular;
            case 23:
                return R.raw.music_regular;
            case 24:
                return R.raw.audio_medium;
            case 26:
                return R.raw.biz_subscriptions_regular;
            case 27:
                return R.raw.news_regular;
            default:
                return R.raw.link_regular;
        }
    }

    public final int b(int i16) {
        if (i16 == 1) {
            return R.raw.biz_mini_program_circle_regular;
        }
        if (i16 == 2) {
            return R.raw.icons_filled_link;
        }
        if (i16 == 3) {
            return R.raw.bottomsheet_icon_fav;
        }
        if (i16 == 4) {
            return R.raw.icons_filled_documentation;
        }
        if (i16 == 8) {
            return R.raw.news_filled;
        }
        if (i16 == 29) {
            return R.raw.ask_filled;
        }
        if (i16 == 30) {
            return R.raw.search_filled;
        }
        switch (i16) {
            case 22:
            case 25:
                return R.raw.icons_filled_channel;
            case 23:
                return R.raw.music_filled;
            case 24:
                return R.raw.audio_filled;
            case 26:
                return R.raw.icon_filled_subscriptions;
            case 27:
                return R.raw.news_filled;
            default:
                return R.raw.icons_filled_link;
        }
    }

    public final CharSequence c(TextView tv5, CharSequence spanText, int i16) {
        o.g(tv5, "tv");
        o.g(spanText, "spanText");
        Context context = tv5.getContext();
        o.f(context, "getContext(...)");
        int iB = is4.a.b(context, (i16 * 12) + 1);
        Context context2 = tv5.getContext();
        o.f(context2, "getContext(...)");
        int iB2 = is4.a.b(context2, ((i16 + 1) * 12) + 1);
        StaticLayout staticLayout = new StaticLayout(spanText, 0, spanText.length(), tv5.getPaint(), iB, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        if (new StaticLayout(spanText, 0, spanText.length(), tv5.getPaint(), iB2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() <= 1) {
            return spanText;
        }
        int lineEnd = staticLayout.getLineEnd(0);
        x xVar = (x) n0.c(x.class);
        Context context3 = tv5.getContext();
        String strSubstring = spanText.toString().substring(0, lineEnd);
        o.f(strSubstring, "substring(...)");
        String strConcat = strSubstring.concat("...");
        ((e) xVar).getClass();
        return a0.i(context3, strConcat);
    }
}
