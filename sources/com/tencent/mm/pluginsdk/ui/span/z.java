package com.tencent.mm.pluginsdk.ui.span;

import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f180850a = Pattern.compile("<a[^>]*href\\s*=\\s*[\"|']\\s*([^>]{0,2048})\\s*[\"|'][^>]*>((\\s|\\S){0,1024}?)</a>");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f180851b = Pattern.compile("<a[^>]*href\\s*=\\s*[\"|']\\s*([^>]{0,2048})\\s*[\"|'][^>]*>((\\s|\\S){0,1024}?)</a>");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f180852c = Pattern.compile("<a.{1,1000}?href\\s*=\\s*[\"|']\\s*(.{1,500}?)\\s*[\"|']\\s*>(.+?)</a>");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f180853d = Pattern.compile("<a.{1,1000}?href\\s*=\\s*[\"|']\\s*(.{1,300}?)\\s*[\"|']\\s*>(.+?)</a>");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f180854e = Pattern.compile("<a.{1,500}?href\\s*=\\s*[\"|']\\s*(.{1,1024}?)\\s*[\"|']\\s*>(.+?)</a>");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f180855f = Pattern.compile("<a.{1,100}?href\\s*=\\s*[\"|']\\s*(.{1,1024}?)\\s*[\"|']\\s*>(.+?)</a>");

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f180856g = Pattern.compile("<_wc_custom_link_.+?color\\s*=\\s*[\"|']\\s*(.+?)\\s*[\"|']\\s*href\\s*=\\s*[\"|']\\s*(.*?)\\s*[\"|']\\s*.*?>(.*?)</_wc_custom_link_>");

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f180857h = Pattern.compile("<textstatus_iconId=\"([^\"]+)\"/>");

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f180858i = Pattern.compile("<_wc_custom_link_.+?\\s*href\\s*=\\s*[\"|']\\s*(.+?)\\s*[\"|']\\s*>(.*?)</_wc_custom_link_>");

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f180859j = Pattern.compile("<img.+?src=\"(.+?)\\.(png|svg)\"/>\\s*");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f180860k = Pattern.compile("weixin://\\S+");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f180861l = Pattern.compile("((?:(http|https|Http|Https|rtsp|Rtsp):\\/\\/(?:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,64}(?:\\:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,25})?\\@)?)?(?:(([-_a-zA-Z0-9]([-_a-zA-Z0-9\\-]{0,61}[-_a-zA-Z0-9]){0,1}\\.)+[a-zA-Z]{2,6}|((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9]))))(?:\\:\\d{1,5})?)(\\/(?:(?:[-_a-zA-Z0-9\\;\\/\\?\\:\\@\\&\\=\\#\\~\\-\\.\\+\\!\\*\\'\\(\\)\\,\\_])|(?:\\%[a-fA-F0-9]{2}))*)?", 2);

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f180862m = Pattern.compile("(http|ftp|https):\\/\\/[\\w\\-_]+(\\.[\\w\\-_]+)+([\\w\\-\\.,@?^=%&amp;:/~\\+#]*[\\w\\-\\@?^=%&amp;/~\\+#])?");

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f180863n = Pattern.compile("[A-Z0-9._%+-]+@[A-Z0-9._-]+\\.[A-Z]+", 2);

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f180864o;

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f180865p;

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f180866q;

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f180867r;

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f180868s;

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f180869t;

    /* renamed from: u, reason: collision with root package name */
    public static final Pattern f180870u;

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f180871v;

    static {
        Pattern.compile("#\u5192\u6ce1#");
        f180864o = Pattern.compile("\\+?(\\d{2,8}([- ]?\\d{3,8}){2,6}|\\d{5,20})([,;]+\\d{0,20}#?){0,5}");
        f180865p = Pattern.compile("weixin://wxpay/\\S+");
        f180866q = Pattern.compile("weixin://dl/\\w+");
        f180867r = Pattern.compile("weixin://dl/business(\\/(?:(?:[a-zA-Z0-9\\;\\/\\?\\:\\@\\&\\=\\#\\~%\\-\\.\\+\\!\\*\\'\\(\\)\\,\\_])|(?:\\%[a-fA-F0-9]{2}))*)?");
        f180868s = Pattern.compile("\\d{1,5}\\s(\\w+[\\s,.]+){2,8}\\d{5}(-\\d{4})?([\\s,]*USA)?", 2);
        f180869t = Pattern.compile("([A-Za-z0-9]{3,})");
        Pattern.compile("^(62[0-9]{14,17})$");
        Pattern.compile("^(1[0-9]{10})$");
        f180870u = Pattern.compile("([#\uff03][^#\uff03\\s,.\uff0c\u3002@]{1,1000})");
        f180871v = Pattern.compile("mp://\\w+");
    }
}
